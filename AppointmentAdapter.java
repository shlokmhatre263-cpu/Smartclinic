package com.example.smartclinic;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class AppointmentAdapter extends BaseAdapter {

    Context context;
    ArrayList<String> patientList, doctorList, dateList, timeList, problemList;

    public AppointmentAdapter(Context context,
                              ArrayList<String> patientList,
                              ArrayList<String> doctorList,
                              ArrayList<String> dateList,
                              ArrayList<String> timeList,
                              ArrayList<String> problemList) {

        this.context = context;
        this.patientList = patientList;
        this.doctorList = doctorList;
        this.dateList = dateList;
        this.timeList = timeList;
        this.problemList = problemList;
    }

    @Override
    public int getCount() {
        return patientList.size();
    }

    @Override
    public Object getItem(int position) {
        return patientList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.appointment_card, parent, false);

        TextView tvPatient = view.findViewById(R.id.tvPatient);
        TextView tvDoctor = view.findViewById(R.id.tvDoctor);
        TextView tvDateTime = view.findViewById(R.id.tvDateTime);
        TextView tvProblem = view.findViewById(R.id.tvProblem);

        tvPatient.setText("Patient: " + patientList.get(position));
        tvDoctor.setText("Doctor: " + doctorList.get(position));
        tvDateTime.setText("Date: " + dateList.get(position) +
                " | Time: " + timeList.get(position));
        tvProblem.setText("Problem: " + problemList.get(position));

        return view;
    }
}