package com.example.bxrgpa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class second extends AppCompatActivity {

    private Spinner spinnerLevel, spinnerFaculty, spinnerCourseCount;
    private Button btnNext;

    private String selectedFaculty = "";
    private int selectedLevel = 0;
    private int selectedCourseCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        spinnerLevel = findViewById(R.id.spinnerLevel);
        spinnerFaculty = findViewById(R.id.spinnerFaculty);
        spinnerCourseCount = findViewById(R.id.spinnerCourseType);
        btnNext = findViewById(R.id.btnNext);

        setupSpinners();

        btnNext.setOnClickListener(v -> {
            if (selectedFaculty.isEmpty() || selectedLevel == 0) {
                Toast.makeText(second.this, "Please select all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(second.this, third.class);
            intent.putExtra("faculty", selectedFaculty);
            intent.putExtra("level", selectedLevel);
            intent.putExtra("courseCount", selectedCourseCount);
            startActivity(intent);
        });
    }

    private void setupSpinners() {

        // 🔹 Level Spinner
        String[] levels = {"Select Level", "100", "200", "300", "400"};
        ArrayAdapter<String> levelAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, levels);
        spinnerLevel.setAdapter(levelAdapter);

        spinnerLevel.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    selectedLevel = Integer.parseInt(levels[position]);
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // 🔹 Faculty Spinner
        String[] faculties = {
                "Select Faculty",
                "Faculty of Computing",
                "Faculty of Natural and Applied Sciences",
                "Faculty of Allied Health Sciences",
                "Faculty Of Social And Management Science",
                "Faculty Of Arts And Humanities"
        };
        ArrayAdapter<String> facultyAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, faculties);
        spinnerFaculty.setAdapter(facultyAdapter);

        spinnerFaculty.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    selectedFaculty = faculties[position];
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // 🔹 Course Count Spinner
        String[] courseCounts = {"Select", "5", "6", "7", "8", "9", "10"};
        ArrayAdapter<String> countAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, courseCounts);
        spinnerCourseCount.setAdapter(countAdapter);

        spinnerCourseCount.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    selectedCourseCount = Integer.parseInt(courseCounts[position]);
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }
}
