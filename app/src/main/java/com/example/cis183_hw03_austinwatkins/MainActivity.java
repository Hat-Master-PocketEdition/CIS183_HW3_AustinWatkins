package com.example.cis183_hw03_austinwatkins;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {    public long getItemId(int position) {return position;}
    StudentAdapter stuAdapter;
    private ArrayList<Student> listOfStudents;
    ListView stuView;
    Button editButton;
    Button searchButton;
    Button addStudent;
    Button del_db;
    Intent main;
    Intent addStudentActivity;
    Intent editStudentActivity;
    Intent addMajor;
    Intent search;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = new DatabaseHelper(this);
        db.initAllTables();
        addMajor = new Intent(MainActivity.this, AddMajor.class);
        search = new Intent(MainActivity.this, Search.class);
        main = new Intent (MainActivity.this, MainActivity.class);
        addStudentActivity = new Intent(MainActivity.this, AddStudent.class);
        editStudentActivity = new Intent(MainActivity.this, UpdateStudent.class);
        stuView = findViewById(R.id.studentListView);


        editButton = findViewById(R.id.btn_main_editMajors);
        addStudent = findViewById(R.id.btn_main_addStudent);
        del_db = findViewById(R.id.btn_del_db);

        onClickListenerListView();
        onClickListener();

        listOfStudents = db.getAllStudentData();

        stuAdapter = new StudentAdapter(this, listOfStudents);
        stuView.setAdapter(stuAdapter);
    }

    private void onClickListenerListView()
    {
        stuView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                Student selected = listOfStudents.get(position);
                //editStudentActivity.putExtra("studentID", position);
                editStudentActivity.putExtra("studentFname", selected.getFname());
                editStudentActivity.putExtra("studentLname", selected.getLname());
                editStudentActivity.putExtra("studentUserame", selected.getUsername());
                editStudentActivity.putExtra("studentEmail", selected.getEmail());
                editStudentActivity.putExtra("studentMajor", selected.getMajor());
                editStudentActivity.putExtra("studentAge", selected.getAge());
                editStudentActivity.putExtra("studentGPA", selected.getGpa());
                startActivity(editStudentActivity);
            }
        });
        stuView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Student eep = listOfStudents.get(position);
                db.delete(eep);
                startActivity(main);
                return true;
            }
        });
    }
    private void onClickListener()
    {
        editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(addMajor);
            }
        });
        addStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(addStudentActivity);
            }
        });
        del_db.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getApplicationContext().deleteDatabase("Students.db");
                finish();
            }
        });
    }
}