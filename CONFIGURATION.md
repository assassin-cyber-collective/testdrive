# Configuration

- Project ID: `rat-test-85f55`
- Realtime Database: `https://rat-test-85f55-default-rtdb.asia-southeast1.firebasedatabase.app/`
- Web API key and web app ID are used only by dashboard's Firebase Web SDK.
- No service account, private key, or admin credential is included.
- Android module does not yet connect to Firebase. The supplied Web app ID is not silently repurposed as an Android registration ID. A dedicated Android Firebase app registration is needed before using native Firebase SDK.
- Optional Gradle property: `firebaseApiKey` (GitHub secret injection can be added when native Firebase auth is implemented). Do not put service-account JSON in repository.
- Rules file: `firebase/database-rules.json`.
