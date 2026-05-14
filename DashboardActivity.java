package com.example.smartclinic;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class DashboardActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    NavigationView navigationView;

    Button btnBook, btnView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);

        btnBook = findViewById(R.id.btnBook);
        btnView = findViewById(R.id.btnView);

        btnBook.setOnClickListener(v ->
                startActivity(new Intent(this, BookAppointmentActivity.class)));

        btnView.setOnClickListener(v ->
                startActivity(new Intent(this, ViewAppointmentActivity.class)));

        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                drawerLayout.closeDrawers();
            }

            else if (id == R.id.nav_book) {
                startActivity(new Intent(this, BookAppointmentActivity.class));
            }

            else if (id == R.id.nav_view) {
                startActivity(new Intent(this, ViewAppointmentActivity.class));
            }

            else if (id == R.id.nav_logout) {

                // CLEAR LOGIN SESSION
                SharedPreferences prefs =
                        getSharedPreferences("SmartClinicPrefs", MODE_PRIVATE);

                SharedPreferences.Editor editor = prefs.edit();
                editor.clear();
                editor.apply();

                startActivity(new Intent(this, LoginActivity.class));
                finish();
            }

            drawerLayout.closeDrawers();
            return true;
        });
    }
}