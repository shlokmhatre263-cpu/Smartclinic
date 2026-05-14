package com.example.smartclinic;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditAppointmentActivity extends AppCompatActivity {

    EditText etPatient, etDoctor, etDate, etTime, etProblem;
    Button btnUpdate;

    DatabaseHelper db;
    int appointmentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_appointment);

        etPatient = findViewById(R.id.etEditPatient);
        etDoctor = findViewById(R.id.etEditDoctor);
        etDate = findViewById(R.id.etEditDate);
        etTime = findViewById(R.id.etEditTime);
        etProblem = findViewById(R.id.etEditProblem);
        btnUpdate = findViewById(R.id.btnUpdate);

        db = new DatabaseHelper(this);

        // Get Data from Intent
        appointmentId = getIntent().getIntExtra("id", -1);
        etPatient.setText(getIntent().getStringExtra("patient"));
        etDoctor.setText(getIntent().getStringExtra("doctor"));
        etDate.setText(getIntent().getStringExtra("date"));
        etTime.setText(getIntent().getStringExtra("time"));
        etProblem.setText(getIntent().getStringExtra("problem"));

        btnUpdate.setOnClickListener(v -> {

            String patient = etPatient.getText().toString().trim();
            String doctor = etDoctor.getText().toString().trim();
            String date = etDate.getText().toString().trim();
            String time = etTime.getText().toString().trim();
            String problem = etProblem.getText().toString().trim();

            if (TextUtils.isEmpty(patient) ||
                    TextUtils.isEmpty(doctor) ||
                    TextUtils.isEmpty(date) ||
                    TextUtils.isEmpty(time) ||
                    TextUtils.isEmpty(problem)) {

                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();
            } else {

                boolean updated = db.updateAppointment(
                        appointmentId, patient, doctor, date, time, problem);

                if (updated) {
                    Toast.makeText(this,
                            "Appointment Updated",
                            Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this,
                            "Update Failed",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}