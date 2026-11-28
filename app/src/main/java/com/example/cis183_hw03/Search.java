//Name: David Sargent
//Date: 11/27/26 - POST-TURKEY DAY
//Desc: Add Search Activity, hands off to our DB, and populates the listview
package com.example.cis183_hw03;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Search extends AppCompatActivity {
    EditText et_j_fname;
    EditText et_j_lname;
    EditText et_j_age;
    EditText et_j_email;
    EditText et_j_uname;
    EditText et_j_minGPA;
    EditText et_j_maxGPA;
    Spinner sp_j_majors;
    ListView lv_j_results;
    Button btn_j_back;
    Button btn_j_search;
    DatabaseHelper db;
    Double minGPA;
    Double maxGPA;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //GUI
        et_j_fname = findViewById(R.id.et_v_search_fname);
        et_j_lname = findViewById(R.id.et_v_search_lname);
        et_j_email = findViewById(R.id.et_v_search_email);
        et_j_age = findViewById(R.id.et_v_search_age);
        et_j_uname = findViewById(R.id.et_v_search_uname);
        et_j_minGPA = findViewById(R.id.et_v_search_gpaMin);
        et_j_maxGPA = findViewById(R.id.et_v_search_gpaMax);
        sp_j_majors = findViewById(R.id.sp_v_search_major);
        lv_j_results = findViewById(R.id.lv_v_search_results);
        btn_j_back = findViewById(R.id.btn_v_search_back);
        btn_j_search = findViewById(R.id.btn_v_search_search);

        db = new DatabaseHelper(this);
        minGPA = null;
        maxGPA = null;
        setButtonEvents();
    }
    private void setButtonEvents()
    {
        btn_j_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Search.this, MainActivity.class));
            }
        });
        btn_j_search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Search Function
            }
        });
    }
}