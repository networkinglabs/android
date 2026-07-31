package com.example.preparation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * HomeActivity displays a welcome message using the name passed
 * from LoginActivity via Intent extras.
 */
public class HomeActivity extends AppCompatActivity {

    TextView welcomeText;
    Button logoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        welcomeText = findViewById(R.id.welcomeText);
        logoutButton = findViewById(R.id.logoutButton);

        // Get the user's name from the Intent extras
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        if (name == null) name = "User";

        welcomeText.setText("Welcome " + name + "!");

        // Simple logout to return to the Register screen
        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Finish HomeActivity to go back to previous activity (Login or Register)
                finish();
            }
        });
    }
}

