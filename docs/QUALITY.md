# Quality checks

```bash
./gradlew assembleDebug lintDebug testDebugUnitTest
python3 docs/check_string_parity.py
```

Instrumented Compose tests live under `app/src/androidTest/` and are run on a device/emulator.
