package com.example.smartclinic;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "Clinic.db";
    private static final int DATABASE_VERSION = 1;

    // User Table
    private static final String TABLE_USERS = "users";
    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_EMAIL = "email";
    private static final String COL_PASSWORD = "password";
    private static final String COL_GENDER = "gender";

    // Appointment Table
    private static final String TABLE_APPOINTMENTS = "appointments";
    private static final String COL_PATIENT = "patient_name";
    private static final String COL_DOCTOR = "doctor_name";
    private static final String COL_DATE = "date";
    private static final String COL_TIME = "time";
    private static final String COL_PROBLEM = "problem";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createUserTable = "CREATE TABLE " + TABLE_USERS + "("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_NAME + " TEXT,"
                + COL_EMAIL + " TEXT,"
                + COL_PASSWORD + " TEXT,"
                + COL_GENDER + " TEXT)";

        String createAppointmentTable = "CREATE TABLE " + TABLE_APPOINTMENTS + "("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_PATIENT + " TEXT,"
                + COL_DOCTOR + " TEXT,"
                + COL_DATE + " TEXT,"
                + COL_TIME + " TEXT,"
                + COL_PROBLEM + " TEXT)";

        db.execSQL(createUserTable);
        db.execSQL(createAppointmentTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_APPOINTMENTS);
        onCreate(db);
    }

    // Insert User
    public boolean insertUser(String name, String email, String password, String gender) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_NAME, name);
        values.put(COL_EMAIL, email);
        values.put(COL_PASSWORD, password);
        values.put(COL_GENDER, gender);

        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }

    // Check Login
    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USERS + " WHERE email=? AND password=?",
                new String[]{email, password});

        return cursor.getCount() > 0;
    }

    // Insert Appointment
    public boolean insertAppointment(String patient, String doctor,
                                     String date, String time, String problem) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_PATIENT, patient);
        values.put(COL_DOCTOR, doctor);
        values.put(COL_DATE, date);
        values.put(COL_TIME, time);
        values.put(COL_PROBLEM, problem);

        long result = db.insert(TABLE_APPOINTMENTS, null, values);
        return result != -1;
    }

    // Get Appointments
    public Cursor getAppointments() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_APPOINTMENTS, null);
    }

    // Delete Appointment by ID
    public void deleteAppointment(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("appointments", "id=?", new String[]{String.valueOf(id)});
    }

    // Update Appointment
    public boolean updateAppointment(int id,
                                     String patient,
                                     String doctor,
                                     String date,
                                     String time,
                                     String problem) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("patient_name", patient);
        values.put("doctor_name", doctor);
        values.put("date", date);
        values.put("time", time);
        values.put("problem", problem);

        int result = db.update("appointments",
                values,
                "id=?",
                new String[]{String.valueOf(id)});

        return result > 0;
    }
}