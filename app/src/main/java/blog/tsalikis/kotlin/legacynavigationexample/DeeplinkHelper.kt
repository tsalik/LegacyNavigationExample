package blog.tsalikis.kotlin.legacynavigationexample

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DeeplinkHelper(
    private val activity: AppCompatActivity,
    private val deeplinkHandler: DeeplinkHandler
) {

    /**
     * Handle deep link from intent data
     */
    fun handleDeepLink(intent: Intent) {
        val data: Uri? = intent.data
        data?.let { uri ->
            handleDeepLink(uri)
        }
    }

    /**
     * Handle deep link from URI
     */
    fun handleDeepLink(uri: Uri) {
        val path = uri.path
        Toast.makeText(activity, "Deep link received: $uri", Toast.LENGTH_LONG).show()

        path?.let {
            when (it) {
                "/activity_a" -> {
                    deeplinkHandler.navigateToActivityA()
                }

                "/activity_a/fragment_a1" -> {
                    deeplinkHandler.navigateToActivityAFragmentA1()
                }

                "/activity_a/fragment_a2" -> {
                    deeplinkHandler.navigateToActivityAFragmentA2()
                }

                "/activity_b" -> {
                    deeplinkHandler.navigateToActivityB()
                }

                "/activity_b/fragment_b1" -> {
                    deeplinkHandler.navigateToActivityBFragmentB1()
                }

                "/activity_b/fragment_b2" -> {
                    // Special case: Cross-activity navigation
                    deeplinkHandler.navigateToActivityBFragmentB2()
                }

                else -> {
                    Toast.makeText(activity, "Unknown deep link path: $path", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }
}
