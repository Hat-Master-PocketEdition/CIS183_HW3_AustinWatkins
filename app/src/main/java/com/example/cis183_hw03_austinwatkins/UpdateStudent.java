package com.example.cis183_hw03_austinwatkins;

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

public class UpdateStudent extends AppCompatActivity {
    Intent main;
    EditText et_edit_fname;
    EditText et_edit_lname;
    EditText et_edit_age;
    EditText et_edit_email;
    EditText et_edit_gpa;
    Spinner sp_edit_major;
    Button btn_save;
    Button btn_back;
    DatabaseHelper db;
    String username;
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
        et_edit_fname = findViewById(R.id.et_update_firstname);
        et_edit_lname = findViewById(R.id.et_update_lastname);
        et_edit_email = findViewById(R.id.et_update_email);
        et_edit_gpa = findViewById(R.id.et_update_gpa);
        et_edit_age = findViewById(R.id.et_update_age);
        sp_edit_major = findViewById(R.id.sp_update_major);

        btn_back = findViewById(R.id.btn_updateStu_back);
        btn_save = findViewById(R.id.btn_updateStu_save);
        Intent intent = getIntent();
        //        editStudentActivity = new Intent(MainActivity.this, UpdateStudent.class);
        main = new Intent(UpdateStudent.this, MainActivity.class);
        db = new DatabaseHelper(this);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, db.getAllMajorNames());
        sp_edit_major.setAdapter(adapter);

        if(intent != null)
        {
            username = intent.getStringExtra("studentUserame");

            String fname = intent.getStringExtra("studentFname");
            String lname = intent.getStringExtra("studentLname");
            String email = intent.getStringExtra("studentEmail");
            String major = intent.getStringExtra("studentMajor");
            int age = intent.getIntExtra("studentAge", 0);
            double gpa = intent.getDoubleExtra("studentGPA", 0.0);

            et_edit_fname.setText(fname);
            et_edit_lname.setText(lname);
            et_edit_email.setText(email);
            et_edit_gpa.setText(String.valueOf(gpa));
            et_edit_age.setText(String.valueOf(age));
            sp_edit_major.setSelection(db.findMajorID(major));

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
                Student eep = new Student();

                eep.setUsername(username);
                eep.setFname(et_edit_fname.getText().toString());
                eep.setLname(et_edit_lname.getText().toString());
                eep.setEmail(et_edit_email.getText().toString());
                eep.setMajor(sp_edit_major.getSelectedItem().toString());
                eep.setAge(Integer.parseInt(et_edit_age.getText().toString()));
                eep.setGpa(Double.parseDouble(et_edit_gpa.getText().toString()));

                db.updateStudent(eep);
                startActivity(main);
            }
        });
    }
}