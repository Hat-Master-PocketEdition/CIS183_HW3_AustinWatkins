package com.example.cis183_hw03_austinwatkins;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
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

public class AddStudent extends AppCompatActivity
{
    EditText et_name;
    EditText et_email;
    EditText et_gpa;
    Spinner sp_major;
    Button btn_add;
    Button btn_back;
    DatabaseHelper db;
    Intent main;
    ArrayAdapter<String> adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        main = new Intent(AddStudent.this, MainActivity.class);

        et_name = findViewById(R.id.addStudentName);
        et_email = findViewById(R.id.addStudentEmail);
        et_gpa = findViewById(R.id.addStudentGPA);
        sp_major = findViewById(R.id.addStudentMajor);
        btn_add = findViewById(R.id.addStudentAddButton);
        btn_back = findViewById(R.id.addStudentBackButton);

        db = new DatabaseHelper(this);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, db.getAllMajorNames());
        sp_major.setAdapter(adapter);
        onClickListeners();
    }
    public void onClickListeners()
    {
        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        btn_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Student addStu = new Student();

                String nameCheck = et_name.getText().toString();
                String mailCheck = et_email.getText().toString();
                String gpaCheck = et_gpa.getText().toString();
                //sp_major.setSelection(0);
                if(!nameCheck.isEmpty() && !mailCheck.isEmpty() && !gpaCheck.isEmpty())
                {
                    addStu.setName(et_name.getText().toString());
                    addStu.setEmail(et_email.getText().toString());
                    addStu.setGpa(Double.parseDouble(et_gpa.getText().toString()));
                    addStu.setMajor(sp_major.getSelectedItem().toString());
                    db.addStudentToDB(addStu);
                    startActivity(main);
                }

            }
        });
    }
}