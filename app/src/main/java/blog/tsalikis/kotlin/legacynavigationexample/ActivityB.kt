package blog.tsalikis.kotlin.legacynavigationexample

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class ActivityB : AppCompatActivity() {

    companion object {
        private const val FRAGMENT_TAG_B1 = "fragment_b1"
        private const val FRAGMENT_TAG_B2 = "fragment_b2"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_b)

        setupButtons()
        handleDeepLink()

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

    private fun handleDeepLink() {
        val data: Uri? = intent.data

        data?.let { uri ->
            val path = uri.path
            Toast.makeText(this, "Deep link received: $uri", Toast.LENGTH_LONG).show()

            path?.let {
                when (it) {
                    "/activity_b" -> {
                        // Already in Activity B
                    }

                    "/activity_b/fragment_b1" -> {
                        loadFragment(FragmentB1(), FRAGMENT_TAG_B1)
                    }

                    "/activity_b/fragment_b2" -> {
                        loadFragment(FragmentB2(), FRAGMENT_TAG_B2)
                    }

                    else -> {
                        Toast.makeText(this, "Unknown deep link path: $path", Toast.LENGTH_SHORT)
                            .show()
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleDeepLink()
    }
}
