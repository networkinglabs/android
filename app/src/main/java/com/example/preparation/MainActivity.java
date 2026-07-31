package com.example.preparation;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity acts as the Register page for this simple demo app.
 * It saves name, email and password in SharedPreferences (plain text) ---
 * IMPORTANT: This is only for learning/exam purposes. Do NOT store real
 * passwords in plain text in production apps.
 */
public class MainActivity extends AppCompatActivity {

    // Views in the layout
    EditText nameInput, emailInput, passwordInput;
    Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connect this Activity to the register layout
        setContentView(R.layout.activity_main);

        // Find views by their IDs (must match the IDs in XML)
        nameInput = findViewById(R.id.nameInput);
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        registerButton = findViewById(R.id.registerButton);

        // When the user clicks REGISTER
        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Read the text from EditTexts
                String name = nameInput.getText().toString().trim();
                String email = emailInput.getText().toString().trim();
                String password = passwordInput.getText().toString();

                // Basic validation: check for empty fields
                if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(
                            MainActivity.this,
                            "Please fill all fields",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                // Save data into SharedPreferences (for demo only)
                SharedPreferences preferences =
                        getSharedPreferences("UserData", MODE_PRIVATE);
                SharedPreferences.Editor editor = preferences.edit();
                editor.putString("name", name);
                editor.putString("email", email);
                editor.putString("password", password);
                editor.apply();

                // Notify user and open Login screen
                Toast.makeText(
                        MainActivity.this,
                        "Registration successful",
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }
}

