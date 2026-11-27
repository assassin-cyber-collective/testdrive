# VXNQR PRO MAX v3.0

এটি Android 11+ এর জন্য owner-controlled support starter project। অ্যাপটি দৃশ্যমান foreground support notification দেখায় এবং মালিক নিজে Start/Stop করতে পারেন। গোপন নজরদারি, নীরব ক্যামেরা/মাইক, arbitrary shell/কোড চালানো, permission bypass বা uninstall আটকানোর ব্যবস্থা নেই।

## Firebase setup
1. Firebase Console-এ project `rat-test-85f55` খুলুন। Dashboard-এর দেওয়া Web config `dashboard/js/app.js`-এ আগে থেকেই বসানো আছে। Firebase client API key গোপন server credential নয়; service-account/private key কখনো যোগ করবেন না।
2. Authentication → Sign-in method → Email/Password enable করুন। Admin account তৈরি করুন।
3. Authentication → Users থেকে admin UID কপি করুন। Realtime Database-এ `admins/{UID}` এর মান boolean `true` দিন। Admin allowlist bootstrap করতে Firebase Console-এর privileged interface ব্যবহার করুন; client app দিয়ে নিজের admin entry তৈরি করা যাবে না।
4. Realtime Database → Rules-এ `firebase/database-rules.json` rules publish করুন। Rules owner UID-কে নিজের device node-এ সীমাবদ্ধ করে; allowlisted admin read/command write পায়।
5. Anonymous Authentication enable করতে পারেন ভবিষ্যৎ device enrollment integration-এর জন্য; বর্তমান Android starter enrollment/REST command execution এখনো wired নয়।

## Dashboard
- Host `dashboard/` and `docs/` together on a static host (GitHub Pages recommended). Keep relative path `../docs/feature-catalog.json` valid; publish repository root so dashboard can reach docs.
- Email/Password admin login করুন। UID `admins/{uid}`-এ `true` না থাকলে access denied হবে।
- Mobile browser থেকেও dashboard responsive।

## Android mobile দিয়ে GitHub Actions
1. ZIP extract করার জন্য Android file manager ব্যবহার করুন। GitHub mobile browser-এ নতুন repository তৈরি করুন।
2. ZIP-এর ভেতরের project root-এর সব file/folder repository root-এ upload করুন; `android/` directory-সহ।
3. GitHub → Actions → Android CI → Run workflow চাপুন, অথবা push করুন।
4. Workflow JDK 17 এবং Gradle 8.9 দিয়ে `:app:assembleDebug` চালায়।
5. সফল হলে Actions run → Artifacts → `vxnqr-pro-max-debug-apk` download করুন, extract করে APK install করুন। Unknown app install permission Android নিজে চাইতে পারে।

## Permission & session
- App খুলে privacy notice পড়ুন। Start visible support চাপলে Android 13+ notification permission চাইবে; deny করলে notification ছাড়া service শুরু হয় না।
- Stop support / Disconnect যেকোনো সময় ব্যবহার করুন। App settings থেকে permission revoke/uninstall করা যায়।
- Camera, microphone, location, contacts, SMS, screen capture permission এই starter build-এ remote command হিসেবে বাস্তবায়িত নয় এবং startup-এ চাওয়া হয় না।

## Limitations / troubleshooting
- বর্তমান APK source Firebase RTDB-তে enroll, heartbeat বা command polling করে না; dashboard device list কেবল rules অনুযায়ী ইতিমধ্যে তৈরি device nodes পড়তে পারে। এই অংশগুলো **পরবর্তী integration scope**, কার্যকর বলে দাবি করা হচ্ছে না।
- Android 11+ foreground service, notification, MediaProjection, role APIs এবং user confirmation বাধ্যতামূলক। Android force-stop, OS/OEM battery policy বা reboot-এর পরে support session বন্ধ হতে পারে। Boot receiver ইচ্ছাকৃতভাবে service auto-start করে না। 24/7 guarantee নেই।
- Gradle build স্থানীয় environment-এ সম্ভব হলে `gradle :app:assembleDebug` চালান; GitHub Actions-এর ফলাফল না দেখা পর্যন্ত build success ধরে নেবেন না।
- Firebase permission denied হলে Rules, signed-in UID এবং `admins/{uid}: true` পরীক্ষা করুন। Dashboard static hosting-এ catalog JSON path 404 হলে repository root-এ `dashboard/` ও `docs/` একসঙ্গে publish করুন।
