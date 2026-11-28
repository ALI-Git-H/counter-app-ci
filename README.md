# CounterApp

A simple Android counter app (increase / decrease / reset) used to demonstrate a CI/CD pipeline with GitHub Actions.

## CI/CD Pipeline

Workflow file: `.github/workflows/android-ci.yml`
Triggers: every push to `main` / `develop`, and every pull request to `main`.

### Stages
| Job | What it does | Depends on |
|---|---|---|
| `code-quality` | Android Lint + Detekt, uploads reports | none |
| `unit-tests` | JUnit tests + test report | code-quality |
| `instrumented-tests` | Espresso tests on emulator, API 28 / 30 / 33 (matrix) | code-quality |
| `build-apk` | Builds the debug APK and uploads it | unit-tests, instrumented-tests |

Gradle dependencies are cached using `actions/setup-java` with `cache: 'gradle'`.

### Run locally
```bash
./gradlew lintDebug
./gradlew detekt
./gradlew testDebugUnitTest
./gradlew connectedDebugAndroidTest   # needs a running emulator/device
./gradlew assembleDebug
```

### Secrets
No secrets are needed for the debug pipeline.
(For release signing you would add `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`
in Settings → Secrets and variables → Actions.)

### Artifacts
Lint report, Detekt report, unit test report, Espresso reports (per API level), and `app-debug.apk`.

## Screenshots

### Successful pipeline
![Pipeline](docs/01-pipeline-success.png)

### Matrix (API 28 / 30 / 33)
![Matrix](docs/02-matrix.png)

### Test results
![Tests](docs/03-test-results.png)

### Artifacts
![Artifacts](docs/04-artifacts.png)