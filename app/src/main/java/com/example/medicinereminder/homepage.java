package com.example.medicinereminder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class homepage extends AppCompatActivity {

    FloatingActionButton addbtn;
    TextView medicine, time;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.homepage);

        addbtn = findViewById(R.id.addbtn);
        medicine = findViewById(R.id.medicine);
        time = findViewById(R.id.time);

        String med = getIntent().getStringExtra("Medicine");
        String Time = getIntent().getStringExtra("Time");

        medicine.setText(med);
        time.setText(Time);

        addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(homepage.this, addreminder.class);
                startActivity(intent);
            }
        });

    }
}