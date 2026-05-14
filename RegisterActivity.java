package com.example.smartclinic;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etEmail, etPassword;
    RadioGroup radioGroup;
    Button btnRegister;
    TextView tvLogin;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize Views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        radioGroup = findViewById(R.id.radioGroup);
        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);

        db = new DatabaseHelper(this);

        // Register Button Click
        btnRegister.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            int selectedId = radioGroup.getCheckedRadioButtonId();

            // Validation
            if (TextUtils.isEmpty(name) ||
                    TextUtils.isEmpty(email) ||
                    TextUtils.isEmpty(password) ||
                    selectedId == -1) {

                Toast.makeText(RegisterActivity.this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();
            } else {

                RadioButton selectedRadio =
                        findViewById(selectedId);
                String gender = selectedRadio.getText().toString();

                boolean inserted =
                        db.insertUser(name, email, password, gender);

                if (inserted) {

                    Toast.makeText(RegisterActivity.this,
                            "Registration Successful",
                            Toast.LENGTH_SHORT).show();

                    // Clear fields
                    etName.setText("");
                    etEmail.setText("");
                    etPassword.setText("");
                    radioGroup.clearCheck();

                    // Go to Login screen
                    Intent intent = new Intent(RegisterActivity.this,
                            LoginActivity.class);
                    startActivity(intent);
                    finish();

                } else {

                    Toast.makeText(RegisterActivity.this,
                            "Registration Failed",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Already have account → Login
        tvLogin.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this,
                    LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}