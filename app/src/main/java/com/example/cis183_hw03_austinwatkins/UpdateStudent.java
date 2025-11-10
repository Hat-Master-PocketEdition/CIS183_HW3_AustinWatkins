package com.example.cis183_hw03_austinwatkins;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class UpdateStudent extends AppCompatActivity {

    EditText et_edit_name;
    EditText et_edit_email;
    EditText et_edit_gpa;
    Spinner sp_edit_major;
    Button btn_save;
    Button btn_back;
    DatabaseHelper db;
    int id;
    Student eep;
    ArrayAdapter<String> adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        et_edit_name = findViewById(R.id.et_update_name);
        et_edit_email = findViewById(R.id.et_update_email);
        et_edit_gpa = findViewById(R.id.et_update_gpa);
        sp_edit_major = findViewById(R.id.sp_update_major);

        btn_back = findViewById(R.id.btn_updateStu_back);
        btn_save = findViewById(R.id.btn_updateStu_save);
        Intent intent = getIntent();

        db = new DatabaseHelper(this);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, db.getAllMajorNames());
        sp_edit_major.setAdapter(adapter);

        if(intent != null)
        {
            id = intent.getIntExtra("studentId", 0);
            String name = intent.getStringExtra("studentName");
            Log.d("OOOOOOOOOOOOOOOPS", name);
            String email = intent.getStringExtra("studentEmail");
            Log.d("OOOOOOOOOOOOOOOPS", email);
            String major = intent.getStringExtra("studentMajor");
            Log.d("OOOOOOOOOOOOOOOPS", major);
            double gpa = intent.getDoubleExtra("studentGPA", 0.0);
            et_edit_name.setText(name);
            et_edit_email.setText(email);
            et_edit_gpa.setText(String.valueOf(gpa));

            Student eep = new Student(name, email, major, gpa);
            onClickListeners();
        }
    }
    private void onClickListeners()
    {
        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        btn_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                db.updateStudent(id, eep);
            }
        });
    }
}