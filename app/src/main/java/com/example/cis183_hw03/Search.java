//Name: David Sargent
//Date: 11/27/26 - POST-TURKEY DAY
//Desc: Add Search Activity, hands off to our DB, and populates the listview
package com.example.cis183_hw03;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Search extends AppCompatActivity {
    EditText et_j_fname;
    EditText et_j_lname;
    EditText et_j_uname;
    EditText et_j_minGPA;
    EditText et_j_maxGPA;
    TextView tv_j_error;
    Spinner sp_j_majors;
    ListView lv_j_results;
    Button btn_j_back;
    Button btn_j_search;
    DatabaseHelper db;
    Double minGPA;
    Double maxGPA;
    SearchAdapter searchAdapter;
    ArrayList<Student> studentList;
    ArrayList<Major> majorList;
    ArrayAdapter<Major> majorSpinAdapter;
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
        et_j_uname = findViewById(R.id.et_v_search_uname);
        et_j_minGPA = findViewById(R.id.et_v_search_gpaMin);
        et_j_maxGPA = findViewById(R.id.et_v_search_gpaMax);
        tv_j_error = findViewById(R.id.tv_v_search_error);
        sp_j_majors = findViewById(R.id.sp_v_search_major);
        lv_j_results = findViewById(R.id.lv_v_search_results);
        btn_j_back = findViewById(R.id.btn_v_search_back);
        btn_j_search = findViewById(R.id.btn_v_search_search);

        db = new DatabaseHelper(this);
        minGPA = null;
        maxGPA = null;
        tv_j_error.setVisibility(View.INVISIBLE);
        setButtonEvents();
        majorList = db.getAllMajors();

        //Make an allMajor object for negating major filter
        Major allMajor = new Major(-1, "All Majors", "SEARCH-ALL");
        majorList.add(0, allMajor);
        majorSpinAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, majorList);
        majorSpinAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp_j_majors.setAdapter(majorSpinAdapter);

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
                //Search Function [Reset Variables post send]
                minGPA = null;
                maxGPA = null;
                String first = et_j_fname.getText().toString().trim();
                String last = et_j_lname.getText().toString().trim();
                String uName = et_j_uname.getText().toString().trim().toLowerCase();
                String minGStr = et_j_minGPA.getText().toString().trim();
                String maxGStr = et_j_maxGPA.getText().toString().trim();
                Major mChoice = (Major) sp_j_majors.getSelectedItem();
                int mCId = mChoice.getId();
                studentList = new ArrayList<>();
                //try-catch for our int + double
                try
                {
                    if(!minGStr.isEmpty())
                    {
                        minGPA = Double.parseDouble(minGStr);
                    }
                    if(!maxGStr.isEmpty())
                    {
                        maxGPA = Double.parseDouble(maxGStr);
                    }
                }
                catch(NumberFormatException e)
                {
                    tv_j_error.setVisibility(View.VISIBLE);
                    tv_j_error.setText("ERROR: Input not a number.");
                    return;
                }
                if(minGPA != null && maxGPA != null && minGPA > maxGPA)
                {
                    tv_j_error.setVisibility(View.VISIBLE);
                    tv_j_error.setText("ERROR: GPA's out of range.");
                    return;
                }
                tv_j_error.setVisibility(View.INVISIBLE);
                studentList = db.searchDataBase(first, last, uName, mCId, minGPA, maxGPA);
                searchAdapter = new SearchAdapter(Search.this, studentList, majorList);
                lv_j_results.setAdapter(searchAdapter);
                clearFields();
            }
        });
    }
    private void clearFields()
    {
        //Clear our variables and fields
        minGPA = null;
        maxGPA = null;
        sp_j_majors.setSelection(0);
        et_j_fname.setText("");
        et_j_lname.setText("");
        et_j_uname.setText("");
        et_j_minGPA.setText("");
        et_j_maxGPA.setText("");
        tv_j_error.setVisibility(View.INVISIBLE);
    }
}