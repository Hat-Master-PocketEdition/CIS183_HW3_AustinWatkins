package com.example.cis183_hw03_austinwatkins;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class AddStudent extends AppCompatActivity
{
    EditText et_firstname;
    EditText et_lastname;
    EditText et_username;
    EditText et_email;
    EditText et_age;
    EditText et_gpa;
    Spinner sp_major;
    TextView errorMessage;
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

        et_firstname = findViewById(R.id.addFirstName);
        et_lastname = findViewById(R.id.addLastName);
        et_username = findViewById(R.id.addStudentUsername);
        et_email = findViewById(R.id.addStudentEmail);
        et_gpa = findViewById(R.id.addStudentGPA);
        et_age = findViewById(R.id.addStudentAge);
        sp_major = findViewById(R.id.addStudentMajor);

        errorMessage = findViewById(R.id.tv_badUsername);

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
                ArrayList<String> usernameCheck = new ArrayList<>();
                usernameCheck = db.getAllUsernames();
                String username = et_username.getText().toString();
                if(!usernameCheck.contains(username))
                {
                    addStu.setUsername(et_username.getText().toString());
                    addStu.setFname(et_firstname.getText().toString());
                    addStu.setLname(et_lastname.getText().toString());
                    addStu.setEmail(et_email.getText().toString());
                    addStu.setGpa(Double.parseDouble(et_gpa.getText().toString()));
                    addStu.setAge(Integer.parseInt(et_age.getText().toString()));
                    addStu.setMajor(sp_major.getSelectedItem().toString());

                    db.addStudentToDB(addStu);
                    startActivity(main);
                }
                else
                {
                    errorMessage.setVisibility(View.VISIBLE);
                }

            }
        });
    }
}