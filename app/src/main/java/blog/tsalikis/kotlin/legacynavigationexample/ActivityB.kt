package blog.tsalikis.kotlin.legacynavigationexample

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class ActivityB : AppCompatActivity(), DeeplinkHandler {

    companion object {
        private const val FRAGMENT_TAG_B1 = "fragment_b1"
        private const val FRAGMENT_TAG_B2 = "fragment_b2"
    }

    private lateinit var deeplinkHelper: DeeplinkHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_b)

        // Initialize DeeplinkHelper
        deeplinkHelper = DeeplinkHelper(this, this)

        setupButtons()
        deeplinkHelper.handleDeepLink(intent)

        // Load default fragment if no fragment is currently shown
        if (savedInstanceState == null) {
            loadFragment(FragmentB1(), FRAGMENT_TAG_B1)
        }
    }

    private fun setupButtons() {
        val btnB1 = findViewById<Button>(R.id.btn_fragment_b1)
        val btnB2 = findViewById<Button>(R.id.btn_fragment_b2)
        val btnActivityA = findViewById<Button>(R.id.btn_activity_a)

        btnB1.setOnClickListener { loadFragment(FragmentB1(), FRAGMENT_TAG_B1) }
        btnB2.setOnClickListener { loadFragment(FragmentB2(), FRAGMENT_TAG_B2) }
        btnActivityA.setOnClickListener {
            val intent = Intent(this, ActivityA::class.java)
            startActivity(intent)
        }
    }

    private fun loadFragment(fragment: Fragment, tag: String) {
        val fragmentManager = supportFragmentManager
        val transaction = fragmentManager.beginTransaction()
        transaction.replace(R.id.fragment_container, fragment, tag)
        transaction.addToBackStack(tag)
        transaction.commit()
    }

    // DeeplinkHandler interface implementations
    override fun navigateToActivityA() {
        val intent = Intent(this, ActivityA::class.java)
        startActivity(intent)
    }

    override fun navigateToActivityAFragmentA1() {
        val intent = Intent(this, ActivityA::class.java)
        val deepLinkUri = Uri.parse("legacynavigation://example.com/activity_a/fragment_a1")
        intent.data = deepLinkUri
        startActivity(intent)
    }

    override fun navigateToActivityAFragmentA2() {
        val intent = Intent(this, ActivityA::class.java)
        val deepLinkUri = Uri.parse("legacynavigation://example.com/activity_a/fragment_a2")
        intent.data = deepLinkUri
        startActivity(intent)
    }

    override fun navigateToActivityB() {
        // Already in Activity B, no action needed
        Toast.makeText(this, "Already in Activity B", Toast.LENGTH_SHORT).show()
    }

    override fun navigateToActivityBFragmentB1() {
        loadFragment(FragmentB1(), FRAGMENT_TAG_B1)
    }

    override fun navigateToActivityBFragmentB2() {
        // Special case: Cross-activity navigation to Activity A Fragment A2
        navigateToActivityAFragmentA2()
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        intent?.let {
            setIntent(it)
            deeplinkHelper.handleDeepLink(it)
        }
    }
}
