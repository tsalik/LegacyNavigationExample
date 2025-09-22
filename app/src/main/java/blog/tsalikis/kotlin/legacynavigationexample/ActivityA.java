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

public class ActivityA extends AppCompatActivity implements DeeplinkHandler {

    private static final String FRAGMENT_TAG_A1 = "fragment_a1";
    private static final String FRAGMENT_TAG_A2 = "fragment_a2";

    private DeeplinkHelper deeplinkHelper;
    private final RouterA router = new RouterA();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_a);

        // Initialize DeeplinkHelper
        deeplinkHelper = new DeeplinkHelper(this, this);

        setupButtons();
        deeplinkHelper.handleDeepLink(getIntent());

        // Load default fragment if no fragment is currently shown
        if (savedInstanceState == null) {
            router.loadFragment(getSupportFragmentManager(), new FragmentA1(), FRAGMENT_TAG_A1);
        }
    }

    private void setupButtons() {
        Button btnA1 = findViewById(R.id.btn_fragment_a1);
        Button btnA2 = findViewById(R.id.btn_fragment_a2);
        Button btnActivityB = findViewById(R.id.btn_activity_b);

        btnA1.setOnClickListener(v -> router.loadFragment(getSupportFragmentManager(), new FragmentA1(), FRAGMENT_TAG_A1));
        btnA2.setOnClickListener(v -> router.loadFragment(getSupportFragmentManager(), new FragmentA2(), FRAGMENT_TAG_A2));
        btnActivityB.setOnClickListener(v -> {
            Intent intent = new Intent(this, ActivityB.class);
            startActivity(intent);
        });
    }

    // DeeplinkHandler interface implementations
    @Override
    public void navigateToActivityA() {
        // Already in Activity A, no action needed
        Toast.makeText(this, "Already in Activity A", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void navigateToActivityAFragmentA1() {
        router.loadFragment(getSupportFragmentManager(), new FragmentA1(), FRAGMENT_TAG_A1);
    }

    @Override
    public void navigateToActivityAFragmentA2() {
        router.loadFragment(getSupportFragmentManager(), new FragmentA2(), FRAGMENT_TAG_A2);
    }

    @Override
    public void navigateToActivityB() {
        Intent intent = new Intent(this, ActivityB.class);
        startActivity(intent);
    }

    @Override
    public void navigateToActivityBFragmentB1() {
        Intent intent = new Intent(this, ActivityB.class);
        Uri deepLinkUri = Uri.parse("legacynavigation://example.com/activity_b/fragment_b1");
        intent.setData(deepLinkUri);
        startActivity(intent);
    }

    @Override
    public void navigateToActivityBFragmentB2() {
        Intent intent = new Intent(this, ActivityB.class);
        Uri deepLinkUri = Uri.parse("legacynavigation://example.com/activity_b/fragment_b2");
        intent.setData(deepLinkUri);
        startActivity(intent);
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        deeplinkHelper.handleDeepLink(intent);
    }
}
