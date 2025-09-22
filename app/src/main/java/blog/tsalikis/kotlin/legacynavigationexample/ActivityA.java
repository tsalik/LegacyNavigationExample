package blog.tsalikis.kotlin.legacynavigationexample;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class ActivityA extends AppCompatActivity {

    private static final String FRAGMENT_TAG_A1 = "fragment_a1";
    private static final String FRAGMENT_TAG_A2 = "fragment_a2";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_a);

        setupButtons();
        handleDeepLink();

        // Load default fragment if no fragment is currently shown
        if (savedInstanceState == null) {
            loadFragment(new FragmentA1(), FRAGMENT_TAG_A1);
        }
    }

    private void setupButtons() {
        Button btnA1 = findViewById(R.id.btn_fragment_a1);
        Button btnA2 = findViewById(R.id.btn_fragment_a2);
        Button btnActivityB = findViewById(R.id.btn_activity_b);

        btnA1.setOnClickListener(v -> loadFragment(new FragmentA1(), FRAGMENT_TAG_A1));
        btnA2.setOnClickListener(v -> loadFragment(new FragmentA2(), FRAGMENT_TAG_A2));
        btnActivityB.setOnClickListener(v -> {
            Intent intent = new Intent(this, ActivityB.class);
            startActivity(intent);
        });
    }

    private void loadFragment(Fragment fragment, String tag) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, fragment, tag);
        transaction.addToBackStack(tag);
        transaction.commit();
    }

    private void handleDeepLink() {
        Intent intent = getIntent();
        Uri data = intent.getData();

        if (data != null) {
            String path = data.getPath();
            Toast.makeText(this, "Deep link received: " + data.toString(), Toast.LENGTH_LONG).show();

            if (path != null) {
                switch (path) {
                    case "/activity_a":
                        // Already in Activity A
                        break;
                    case "/activity_a/fragment_a1":
                        loadFragment(new FragmentA1(), FRAGMENT_TAG_A1);
                        break;
                    case "/activity_a/fragment_a2":
                        loadFragment(new FragmentA2(), FRAGMENT_TAG_A2);
                        break;
                    default:
                        Toast.makeText(this, "Unknown deep link path: " + path, Toast.LENGTH_SHORT).show();
                        break;
                }
            }
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleDeepLink();
    }
}
