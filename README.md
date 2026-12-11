# my-portfolio-android
## Batch 2 — local bank SMS import

Implemented in this batch:
- Room database for bank sender accounts and transactions.
- SMS sender allowlist, manual import of existing inbox messages, and automatic processing of new incoming SMS from allowlisted senders.
- Persian/Arabic digit normalization, basic Persian/English deposit/withdrawal detection, OTP rejection, transaction fingerprint deduplication, and reported-balance snapshots.
- Accounts and transactions screens backed by the local database.

### First-run setup
1. Install the debug APK on your own test device.
2. Open the **پیامک** tab.
3. Enter the exact sender IDs/numbers used by your bank, separated by commas.
4. Grant Android SMS permissions when prompted.
5. Tap **واردسازی پیامک‌های قبلی** for inbox history. New messages from those senders are processed automatically afterwards.

All processing is local. The app does not upload SMS content. The parser is a conservative generic first pass, not a certified template for every bank and every SMS wording. Review imported records during testing; bank-specific templates and edge cases should be added from redacted sample messages. Amount units are preserved as Rial/Toman/unknown and are not silently converted. The displayed account balance is updated only from a timestamped balance explicitly present in an SMS; older SMS cannot overwrite a newer reported balance.

**Build note:** Room 2.6.1 and Kotlin KAPT are added. Use Android Studio with JDK 17 and Gradle sync to build. The source archive used as the starting point did not include `gradlew`/Gradle wrapper, and this environment did not have Gradle installed, so a full Android build could not be run here.
