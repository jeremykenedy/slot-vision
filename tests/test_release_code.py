"""Exercise the artifact metadata gate without requiring an Android device."""
import os
from pathlib import Path
import re
import shlex
import subprocess
import sys
import tempfile
import unittest

ROOT = Path(__file__).resolve().parents[1]
SOURCE = (ROOT / 'build.sh').read_text()
VERSION = re.search(r'VERSION_NAME:-([^}]+)', SOURCE)[1]
CODE = int(re.search(r'VERSION_CODE:-([0-9]+)', SOURCE)[1])


class ReleaseCodeChecks(unittest.TestCase):
    def run_check(self, badging):
        with tempfile.TemporaryDirectory() as folder:
            sdk = Path(folder)
            aapt = sdk / 'build-tools/36.0.0/aapt'
            aapt.parent.mkdir(parents=True)
            aapt.write_text("#!/bin/sh\nprintf '%s\\n' " + shlex.quote(badging) + '\n')
            aapt.chmod(0o755)
            return subprocess.run(
                [sys.executable, str(ROOT / 'scripts/check-release-code.py'), str(sdk / 'candidate.apk')],
                env={**os.environ, 'ANDROID_HOME': str(sdk)}, capture_output=True, text=True)

    def badging(self, code=CODE, version=VERSION, package='com.jeremykenedy.reelatrium'):
        return f"package: name='{package}' versionCode='{code}' versionName='{version}'"

    def test_declared_release_can_replace_known_installed_codes(self):
        result = self.run_check(self.badging())
        self.assertEqual(result.returncode, 0, result.stderr)
        self.assertGreater(CODE, 15)

    def test_old_published_and_development_codes_are_rejected(self):
        for code in (2, 3, 8, 15):
            with self.subTest(code=code):
                result = self.run_check(self.badging(code=code))
                self.assertNotEqual(result.returncode, 0)
                self.assertIn('must exceed installed', result.stderr)

    def test_wrong_package_version_and_unreadable_metadata_are_rejected(self):
        for badging in (self.badging(package='other.package'), self.badging(version='0.0.0'),
                        self.badging(code=CODE + 1), 'no readable package'):
            with self.subTest(badging=badging):
                self.assertNotEqual(self.run_check(badging).returncode, 0)
