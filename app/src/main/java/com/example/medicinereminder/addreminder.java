package com.example.medicinereminder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class addreminder extends AppCompatActivity {

    EditText medicine, time;
    Button setreminder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addreminder);

        medicine = findViewById(R.id.medicine);
        time = findViewById(R.id.time);
        setreminder = findViewById(R.id.setreminder);


        setreminder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String med = medicine.getText().toString().trim();
                String t = time.getText().toString().trim();

                if (med.isEmpty()) {
                    Toast.makeText(addreminder.this, "ENTER MEDICINE", Toast.LENGTH_SHORT).show();
                    return;
                } if ( t.isEmpty()) {
                    Toast.makeText(addreminder.this, "ENTER TIME", Toast.LENGTH_SHORT).show();
                    return;
                }


                Intent intent = new Intent(addreminder.this, homepage.class);
                intent.putExtra("Medicine", med);
                intent.putExtra("Time", t);
                startActivity(intent);
            }
        });

    }
}