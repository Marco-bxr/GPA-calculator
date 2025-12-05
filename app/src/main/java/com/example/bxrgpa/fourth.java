package com.example.bxrgpa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class fourth extends AppCompatActivity {

    private TextView tvGpa, tvMessage;
    private Button btnRecalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fourth);

        tvGpa = findViewById(R.id.tvGpa);
        tvMessage = findViewById(R.id.tvMessage);
        btnRecalculate = findViewById(R.id.btnRecalculate);


        double gpa = getIntent().getDoubleExtra("GPA_VALUE", 0.0);
        tvGpa.setText(String.format("%.2f", gpa));


        tvMessage.setText(getMessageForGpa(gpa));


        btnRecalculate.setOnClickListener(v -> {
            Intent intent = new Intent(fourth.this, third.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private String getMessageForGpa(double gpa) {
        if (gpa >= 4.50) {
            return "Supreme intellect detected. You might be able to work for BXR👌  – BXR";
        } else if (gpa >= 3.80) {
            return "Elite performance! You’re cooking something genius😁. – BXR";
        } else if (gpa >= 3.50) {
            return "You’re doing great — one more push and you’re legendary😊. – BXR";
        } else if (gpa >= 3.00) {
            return "Solid work! You’ve got brains and consistency. – BXR";
        } else if (gpa >= 2.50) {
            return "Not bad, but greatness doesn’t sleep. – BXR";
        } else if (gpa >= 2.00) {
            return "You passed, but GPA said 'do better next time.' – BXR";
        } else if (gpa >= 1.50) {
            return "You’re skating on thin ice, scholar. – BXR";
        } else if (gpa >= 1.00) {
            return "Crisis mode activated — exams hit hard huh? – BXR";
        } else if (gpa > 0.00) {
            return "At least you showed up… that’s something. – BXR";
        } else {
            return "GPA not found. Maybe the GPA found you instead. – BXR";
        }
    }
}
