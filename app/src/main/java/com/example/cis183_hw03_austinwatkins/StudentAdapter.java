package com.example.cis183_hw03_austinwatkins;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class StudentAdapter extends BaseAdapter
{
    Context context;
    ArrayList<Student> studentList;
    public StudentAdapter(Context c, ArrayList<Student> ls)
    {
        context = c;
        studentList = ls;
    }

    @Override
    public int getCount() {return studentList.size();}
    @Override
    public Object getItem(int position) {return studentList.get(position);}
    @Override
    public long getItemId(int position) {return position;}
    @Override
    public View getView(int position, View view, ViewGroup parent)
    {

            LayoutInflater mInflator = (LayoutInflater) context.getSystemService(MainActivity.LAYOUT_INFLATER_SERVICE);
            view = mInflator.inflate(R.layout.activity_student_cell, null);


        TextView tv_name = view.findViewById(R.id.stuCellNAME);
        TextView tv_email = view.findViewById(R.id.stuCellEMAIL);
        TextView tv_major = view.findViewById(R.id.stuCellMAJOR);
        TextView tv_gpa = view.findViewById(R.id.stuCellGPA);
        TextView tv_user = view.findViewById(R.id.stuCellUSERNAME);
        TextView tv_age = view.findViewById(R.id.stuCellAGE);

        Student stu = studentList.get(position);

        tv_name.setText(stu.getFname() + " " + stu.getLname());
        tv_email.setText(stu.getEmail());
        tv_major.setText("Major: " + stu.getMajor());
        tv_gpa.setText("GPA: " + stu.getGpa());
        tv_user.setText(stu.getUsername());
        tv_age.setText("AGE: " + stu.getAge());
        //view.setBackgroundColor(Color.parseColor("#FFFF00"));

        return view;
    }
}
