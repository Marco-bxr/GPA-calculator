package com.example.bxrgpa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class third extends AppCompatActivity {

    private LinearLayout layoutCourses;
    private Button btnCalculate;
    private CourseDatabaseHelper dbHelper;
    private Map<String, Integer> gradePoints;
    private List<String> availableCourses;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        layoutCourses = findViewById(R.id.layoutCourses);
        btnCalculate = findViewById(R.id.btnCalculate);
        dbHelper = new CourseDatabaseHelper(this);

        // Grade → GPA points mapping
        gradePoints = new HashMap<>();
        gradePoints.put("A", 5);
        gradePoints.put("B", 4);
        gradePoints.put("C", 3);
        gradePoints.put("D", 2);
        gradePoints.put("E", 1);
        gradePoints.put("F", 0);

        // Get data from previous activity
        String faculty = getIntent().getStringExtra("faculty");
        int level = getIntent().getIntExtra("level", 0);
        int courseCount = getIntent().getIntExtra("courseCount", 0);

        availableCourses = dbHelper.getCoursesByFacultyAndLevel(faculty, level);

        if (availableCourses.isEmpty()) {
            TextView noCourses = new TextView(this);
            noCourses.setText("No courses found for " + faculty + " (" + level + " level)");
            layoutCourses.addView(noCourses);
            return;
        }

        loadCourseRows(courseCount);

        btnCalculate.setOnClickListener(v -> calculateGpa());
    }

    private void loadCourseRows(int courseCount) {

        ArrayAdapter<String> courseAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                createCourseOptions()
        );


        ArrayAdapter<String> gradeAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Select Grade", "A", "B", "C", "D", "E", "F"}
        );

        for (int i = 0; i < courseCount; i++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(10, 20, 10, 20);

            Spinner courseSpinner = new Spinner(this);
            courseSpinner.setAdapter(courseAdapter);
            courseSpinner.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));

            Spinner gradeSpinner = new Spinner(this);
            gradeSpinner.setAdapter(gradeAdapter);
            gradeSpinner.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));

            row.addView(courseSpinner);
            row.addView(gradeSpinner);
            layoutCourses.addView(row);
        }
    }

    private String[] createCourseOptions() {
        String[] options = new String[availableCourses.size() + 1];
        options[0] = "Select Course";
        for (int i = 0; i < availableCourses.size(); i++) {
            options[i + 1] = availableCourses.get(i);
        }
        return options;
    }

    private void calculateGpa() {
        double totalPoints = 0;
        double totalCredits = 0;

        for (int i = 0; i < layoutCourses.getChildCount(); i++) {
            LinearLayout row = (LinearLayout) layoutCourses.getChildAt(i);
            Spinner courseSpinner = (Spinner) row.getChildAt(0);
            Spinner gradeSpinner = (Spinner) row.getChildAt(1);

            String courseName = courseSpinner.getSelectedItem().toString();
            String grade = gradeSpinner.getSelectedItem().toString();

            if (courseName.equals("Select Course") || grade.equals("Select Grade")) {
                Toast.makeText(this, "Please select all courses and grades.", Toast.LENGTH_SHORT).show();
                return;
            }

            int credit = dbHelper.getCreditForCourse(courseName);
            int gradePoint = gradePoints.getOrDefault(grade, 0);

            totalPoints += credit * gradePoint;
            totalCredits += credit;
        }

        double gpa = totalCredits > 0 ? totalPoints / totalCredits : 0.0;

        Intent intent = new Intent(third.this, fourth.class);
        intent.putExtra("GPA_VALUE", gpa);
        startActivity(intent);
    }
}
