package com.example.recordfive;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.example.recordfive.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private static final String TAG = "FragmentLifecycle";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        // Load the initial fragment if this is the first time the activity is created
        if (savedInstanceState == null) {
            loadFragment(new FirstFragment(), false);
        }

        binding.fab.setOnClickListener(view -> {
            // Example of dynamically replacing fragment on FAB click
            loadFragment(new SecondFragment(), true);
        });
    }

    /**
     * Helper method to perform fragment transactions.
     *
     * FragmentTransaction methods:
     * - add(): Adds a fragment to the activity state. It doesn't remove existing fragments in the container.
     * - replace(): Removes an existing fragment from a container and adds a new fragment.
     * - remove(): Removes an existing fragment.
     * - addToBackStack(): Adds this transaction to the back stack, allowing the user to navigate back.
     * - commit(): Schedules a commit of this transaction.
     */
    public void loadFragment(Fragment fragment, boolean addToBackStack) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        // Using replace() to dynamically swap fragments in the container
        transaction.replace(R.id.fragment_container, fragment);

        if (addToBackStack) {
            // Allows the user to press 'Back' to return to the previous fragment
            transaction.addToBackStack(null);
        }

        transaction.commit();
    }
}
