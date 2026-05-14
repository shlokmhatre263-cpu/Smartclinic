package com.example.smartclinic;

import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ViewAppointmentActivity extends AppCompatActivity {

    ListView listViewAppointments;
    DatabaseHelper db;

    // Make lists GLOBAL (important for Edit feature)
    ArrayList<String> patientList;
    ArrayList<String> doctorList;
    ArrayList<String> dateList;
    ArrayList<String> timeList;
    ArrayList<String> problemList;
    ArrayList<Integer> idList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_appointment);

        listViewAppointments = findViewById(R.id.listViewAppointments);
        db = new DatabaseHelper(this);

        loadAppointments();

        // ---------------------------
        // CLICK → EDIT
        // ---------------------------
        listViewAppointments.setOnItemClickListener((parent, view, position, id) -> {

            Intent intent = new Intent(this, EditAppointmentActivity.class);

            intent.putExtra("id", idList.get(position));
            intent.putExtra("patient", patientList.get(position));
            intent.putExtra("doctor", doctorList.get(position));
            intent.putExtra("date", dateList.get(position));
            intent.putExtra("time", timeList.get(position));
            intent.putExtra("problem", problemList.get(position));

            startActivity(intent);
        });

        // ---------------------------
        // LONG CLICK → DELETE
        // ---------------------------
        listViewAppointments.setOnItemLongClickListener((parent, view, position, id) -> {

            int appointmentId = idList.get(position);

            new AlertDialog.Builder(this)
                    .setTitle("Delete Appointment")
                    .setMessage("Are you sure you want to delete this appointment?")
                    .setPositiveButton("Yes", (dialog, which) -> {

                        db.deleteAppointment(appointmentId);
                        loadAppointments(); // Refresh list
                    })
                    .setNegativeButton("No", null)
                    .show();

            return true;
        });
    }

    // -----------------------------------
    // LOAD APPOINTMENTS FROM DATABASE
    // -----------------------------------
    private void loadAppointments() {

        Cursor cursor = db.getAppointments();

        patientList = new ArrayList<>();
        doctorList = new ArrayList<>();
        dateList = new ArrayList<>();
        timeList = new ArrayList<>();
        problemList = new ArrayList<>();
        idList = new ArrayList<>();

        if (cursor.getCount() == 0) {
            // Optional: You can handle empty state here
        } else {

            while (cursor.moveToNext()) {

                idList.add(cursor.getInt(0));
                patientList.add(cursor.getString(1));
                doctorList.add(cursor.getString(2));
                dateList.add(cursor.getString(3));
                timeList.add(cursor.getString(4));
                problemList.add(cursor.getString(5));
            }
        }

        AppointmentAdapter adapter = new AppointmentAdapter(
                this,
                patientList,
                doctorList,
                dateList,
                timeList,
                problemList);

        listViewAppointments.setAdapter(adapter);
    }

    // -----------------------------------
    // REFRESH AFTER EDIT
    // -----------------------------------
    @Override
    protected void onResume() {
        super.onResume();
        loadAppointments(); // Reload data after update
    }
}