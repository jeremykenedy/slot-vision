#!/usr/bin/env python3
"""Check the built APK against the supported installed version codes."""
import os
from pathlib import Path
import re
import subprocess
import sys

root = Path(__file__).resolve().parents[1]
apk = Path(sys.argv[1]) if len(sys.argv) > 1 else root / 'build/slot-vision.apk'
sdk = Path(os.environ.get('ANDROID_HOME') or Path.home() / 'Library/Android/sdk')
badging = subprocess.check_output(
    [str(sdk / 'build-tools/36.0.0/aapt'), 'dump', 'badging', str(apk)], text=True)
package = re.search(r"package: name='([^']+)' versionCode='(\d+)' versionName='([^']+)'", badging)
if package is None:
    raise SystemExit('The APK has no readable package version.')
name, code, version = package.groups()
code = int(code)
source = (root / 'build.sh').read_text()
expected_code = int(re.search(r'VERSION_CODE:-([0-9]+)', source)[1])
expected_version = re.search(r'VERSION_NAME:-([^}]+)', source)[1]
if code <= 15:
    raise SystemExit('Android version code must exceed installed Slot Vision codes 8 and 15.')
if name != 'com.jeremykenedy.reelatrium' or code != expected_code or version != expected_version:
    raise SystemExit('The APK package or version differs from the declared release.')
print(f'Verified {version}, Android code {code}, above installed codes 8 and 15.')
