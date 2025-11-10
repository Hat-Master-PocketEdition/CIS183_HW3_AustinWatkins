package com.example.cis183_hw03_austinwatkins;

import android.bluetooth.BluetoothClass;
import android.opengl.Visibility;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class AddMajor extends AppCompatActivity {

    TextView tv_warning;
    EditText et_majorInput;
    EditText et_majorPrefix;
    Button btn_add;
    Button btn_back;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_major);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn_add = findViewById(R.id.majorAddButton);
        btn_back = findViewById(R.id.majorBackButton);
        et_majorInput = findViewById(R.id.addNewMajor);
        tv_warning = findViewById(R.id.addMajorWarning);
        et_majorPrefix = findViewById(R.id.et_addMajor_Prefix);

        db = new DatabaseHelper(this);

        onClickListeners();
    }

    private void onClickListeners()
    {
        btn_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Major meep = new Major();
                String newMajorName = et_majorInput.getText().toString();
                ArrayList<String> list = db.getAllMajorNames();

                //Log.d("LISTPRINT", list.get(i) + ", " + newMajorName);

                if (list.contains(newMajorName))
                {
                    tv_warning.setVisibility(View.VISIBLE);
                }
                else
                {
                    meep.setName(et_majorInput.getText().toString());
                    meep.setPrefix(et_majorPrefix.getText().toString());
                    meep.setId(list.size() + 1);
                    db.addMajorToDB(meep);
                }
            }
        });
        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}