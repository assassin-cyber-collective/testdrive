package com.vxnqr.promax

/** Native Firebase enrollment is intentionally not wired: supplied appId is a Web app ID.
 * Add a dedicated Android Firebase app registration before enabling native auth/database access.
 */
object FirebaseManager { const val DATABASE_URL="https://rat-test-85f55-default-rtdb.asia-southeast1.firebasedatabase.app/"; const val NATIVE_INTEGRATION_STATUS="Not implemented" }
