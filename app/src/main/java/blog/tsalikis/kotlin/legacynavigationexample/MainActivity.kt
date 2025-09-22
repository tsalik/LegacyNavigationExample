package blog.tsalikis.kotlin.legacynavigationexample

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupUI()
    }

    private fun setupUI() {
        val titleText = findViewById<TextView>(R.id.text_title)
        titleText.text = "Legacy Navigation Example\nDeep Link Testing"

        // Navigation buttons
        findViewById<Button>(R.id.btn_activity_a).setOnClickListener {
            startActivity(Intent(this, ActivityA::class.java))
        }

        findViewById<Button>(R.id.btn_activity_b).setOnClickListener {
            startActivity(Intent(this, ActivityB::class.java))
        }

        // Deep link testing buttons
        findViewById<Button>(R.id.btn_deeplink_a1).setOnClickListener {
            testDeepLink("legacynavigation://example.com/activity_a/fragment_a1")
        }

        findViewById<Button>(R.id.btn_deeplink_a2).setOnClickListener {
            testDeepLink("legacynavigation://example.com/activity_a/fragment_a2")
        }

        findViewById<Button>(R.id.btn_deeplink_b1).setOnClickListener {
            testDeepLink("legacynavigation://example.com/activity_b/fragment_b1")
        }

        findViewById<Button>(R.id.btn_deeplink_b2).setOnClickListener {
            testDeepLink("legacynavigation://example.com/activity_b/fragment_b2")
        }
    }

    private fun testDeepLink(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
    }
}
