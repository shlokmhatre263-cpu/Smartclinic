package com.example.smartclinic;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class BookAppointmentActivity extends AppCompatActivity {

    EditText etPatientName, etProblem;
    Spinner spDoctor;
    Button btnDate, btnTime, btnBookNow;

    String selectedDate = "";
    String selectedTime = "";

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_appointment);

        etPatientName = findViewById(R.id.etPatientName);
        etProblem = findViewById(R.id.etProblem);
        spDoctor = findViewById(R.id.spDoctor);
        btnDate = findViewById(R.id.btnDate);
        btnTime = findViewById(R.id.btnTime);
        btnBookNow = findViewById(R.id.btnBookNow);

        db = new DatabaseHelper(this);

        // Spinner Data
        String[] doctors = {
                "Select Doctor",
                "Dr. Sharma - Cardiologist",
                "Dr. Patel - Dentist",
                "Dr. Mehta - General Physician",
                "Dr. Khan - Orthopedic"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        doctors);

        spDoctor.setAdapter(adapter);

        // Date Picker
        btnDate.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            DatePickerDialog datePickerDialog =
                    new DatePickerDialog(BookAppointmentActivity.this,
                            (view, year, month, dayOfMonth) -> {
                                selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;
                                btnDate.setText(selectedDate);
                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH));

            datePickerDialog.show();
        });

        // Time Picker
        btnTime.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            TimePickerDialog timePickerDialog =
                    new TimePickerDialog(BookAppointmentActivity.this,
                            (view, hourOfDay, minute) -> {
                                selectedTime = hourOfDay + ":" + minute;
                                btnTime.setText(selectedTime);
                            },
                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),
                            true);

            timePickerDialog.show();
        });

        // Book Appointment
        btnBookNow.setOnClickListener(v -> {

            String patient = etPatientName.getText().toString().trim();
            String doctor = spDoctor.getSelectedItem().toString();
            String problem = etProblem.getText().toString().trim();

            if (TextUtils.isEmpty(patient) ||
                    doctor.equals("Select Doctor") ||
                    TextUtils.isEmpty(selectedDate) ||
                    TextUtils.isEmpty(selectedTime) ||
                    TextUtils.isEmpty(problem)) {

                Toast.makeText(BookAppointmentActivity.this,
                        "Please fill all details",
                        Toast.LENGTH_SHORT).show();
            } else {

                boolean inserted = db.insertAppointment(
                        patient, doctor, selectedDate, selectedTime, problem);

                if (inserted) {

                    Toast.makeText(BookAppointmentActivity.this,
                            "Appointment Booked Successfully",
                            Toast.LENGTH_SHORT).show();

                    Toast.makeText(this,
                            "Appointment Confirmed. Please visit clinic on selected date.",
                            Toast.LENGTH_LONG).show();

                    finish();

                } else {

                    Toast.makeText(BookAppointmentActivity.this,
                            "Booking Failed",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}