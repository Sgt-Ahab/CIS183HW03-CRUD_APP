//Name: David Sargent
//Date: 11/27/26 - Happy midnight TURKEY DAY +
//Desc: EditStudent activity, switch modes on SessionData == null
package com.example.cis183_hw03;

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

public class EditStudent extends AppCompatActivity {
    TextView tv_j_modeBanner;
    TextView tv_j_errorLabel;
    EditText et_j_fname;
    EditText et_j_lname;
    EditText et_j_age;
    EditText et_j_gpa;
    EditText et_j_eName;
    EditText et_j_uName;
    Spinner sp_j_major;
    Button btn_j_back;
    Button btn_j_push;
    ArrayAdapter<Major> mAdapter;
    DatabaseHelper db;
    boolean ReferenceCheck;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //GUI
        tv_j_modeBanner = findViewById(R.id.tv_v_edit_modeBanner);
        tv_j_errorLabel = findViewById(R.id.tv_v_edit_errorLabel);
        et_j_fname = findViewById(R.id.et_v_edit_fName);
        et_j_lname = findViewById(R.id.et_v_edit_LName);
        et_j_age = findViewById(R.id.et_v_edit_age);
        et_j_gpa = findViewById(R.id.et_v_edit_gpa);
        et_j_uName = findViewById(R.id.et_v_edit_uName);
        et_j_eName = findViewById(R.id.et_v_edit_eName);
        sp_j_major = findViewById(R.id.sp_v_edit_major);
        btn_j_back = findViewById(R.id.btn_v_edit_back);
        btn_j_push = findViewById(R.id.btn_v_edit_push);
        //Init db helper
        db = new DatabaseHelper(this);

        ArrayList<Major> majorList = db.getAllMajors();
        //Adapter [Use ArrayAdapter to add the spinner item from the list]
        mAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, majorList);
        mAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp_j_major.setAdapter(mAdapter);
        //Compiler recommends: ReferenceCheck = SessionData.getReferenceStudent() != null;
        //MY WAY; COMPILER FOR NEXT TIME LOL
        if(SessionData.getReferenceStudent() == null)
        {
            ReferenceCheck = false;
        }
        else
        {
            ReferenceCheck = true;
        }
        setButtonEvents();
        setPageMode(ReferenceCheck);
        //VIEW. for visibility
        tv_j_errorLabel.setVisibility(View.INVISIBLE);
    }
    private void setPageMode(boolean b)
    {
        if(b)
        {
            //This is our Edit Mode
            tv_j_modeBanner.setText("EDIT STUDENT MODE");
            Student s = SessionData.getReferenceStudent();
            et_j_fname.setText(s.getfName());
            et_j_lname.setText(s.getlName());
            //Use String.valueOf()
            et_j_age.setText(String.valueOf(s.getAge()));
            et_j_gpa.setText(String.valueOf(s.getGPA()));
            //Convert the other way: Integer.parse(); Double.parseDouble()
            et_j_eName.setText(s.getEmail());
            et_j_uName.setText(s.getuName());
            //Account for Zero-based spinner index
            sp_j_major.setSelection(s.getMajor() - 1);
            et_j_uName.setEnabled(false);
            btn_j_push.setText("Update");
        }
        else
        {
            //This is adding a student
            tv_j_modeBanner.setText("ADD STUDENT MODE");
            et_j_uName.setEnabled(true);
            Student s = new Student();
            btn_j_push.setText("Add");
        }
    }
    private void setButtonEvents()
    {
        btn_j_push.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                pushData();
            }
        });
        btn_j_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(EditStudent.this, MainActivity.class));
            }
        });
    }
    //Universal Push, does not care what mode, either way a student object is assembled and sent
    //use the reference check, to signify if we need db.
    private void pushData()
    {
        if(ReferenceCheck)
        {
            //Edit mode, ID already exists
            String fname = et_j_fname.getText().toString();
            String lname = et_j_lname.getText().toString();
            String email = et_j_eName.getText().toString();
            String ageStr = et_j_age.getText().toString().trim();
            String gpaStr = et_j_gpa.getText().toString().trim();
            Major major = (Major) sp_j_major.getSelectedItem();
            int majorId = major.getId();
            boolean emptyFields= fname.isEmpty() || lname.isEmpty() || email.isEmpty() || ageStr.isEmpty() || gpaStr.isEmpty();
            if(emptyFields)
            {
                //One of the fields is empty, raise an error
                tv_j_errorLabel.setVisibility(View.VISIBLE);
                tv_j_errorLabel.setText("ERROR: Empty field detected, no empty fields.");
            }
            else
            {
                try
                {
                    int age = Integer.parseInt(ageStr);
                    double gpa = Double.parseDouble(gpaStr);
                    if((age >= 18) && (gpa >= 0.0 && gpa <= 4.0))
                    {
                        Student s = SessionData.getReferenceStudent();
                        s.setfName(fname);
                        s.setlName(lname);
                        s.setEmail(email);
                        s.setAge(age);
                        s.setGPA(gpa);
                        s.setMajor(majorId);
                        db.updateStudent(s);
                        tv_j_errorLabel.setVisibility(View.INVISIBLE);
                        startActivity(new Intent(EditStudent.this, MainActivity.class));
                    }
                    else
                    {
                        tv_j_errorLabel.setVisibility(View.VISIBLE);
                        tv_j_errorLabel.setText("ERROR: Numbers are out of range, retry.");
                    }
                }
                catch (NumberFormatException e)
                {
                    tv_j_errorLabel.setVisibility(View.VISIBLE);
                    tv_j_errorLabel.setText("ERROR: Numbers + decimals for age & GPA.");
                }


            }


        }
        else
        {
            //Add Mode, id may/may not; clean!
            String fname = et_j_fname.getText().toString();
            String lname = et_j_lname.getText().toString();
            String email = et_j_eName.getText().toString();
            String uName = et_j_uName.getText().toString().trim().toLowerCase();
            String ageStr = et_j_age.getText().toString().trim();
            String gpaStr = et_j_gpa.getText().toString().trim();
            Major major = (Major) sp_j_major.getSelectedItem();
            int majorId = major.getId();
            boolean emptyFields = fname.isEmpty() || lname.isEmpty() || email.isEmpty() || ageStr.isEmpty() || gpaStr.isEmpty() || uName.isEmpty();
            if(emptyFields)
            {
                //One of the fields is empty, raise an error
                tv_j_errorLabel.setVisibility(View.VISIBLE);
                tv_j_errorLabel.setText("ERROR: Empty field detected, no empty fields.");
            }
            else
            {
                //Try/catch for preventing - | . from disrupting the GPA
                try
                {
                    int age = Integer.parseInt(ageStr);
                    double gpa = Double.parseDouble(gpaStr);
                    if((age >= 18) && (gpa >= 0.0 && gpa <= 4.0))
                    {
                        if(!db.UsernameExists(uName))
                        {
                            //Our username exists, make the add section
                            Student s = new Student(fname, lname, uName, email, age, gpa, majorId);
                            db.addStudent(s);
                            tv_j_errorLabel.setVisibility(View.INVISIBLE);
                            clearEntries();

                        }
                        else
                        {
                            tv_j_errorLabel.setVisibility(View.VISIBLE);
                            tv_j_errorLabel.setText("ERROR: Username already exists.");
                        }
                    }
                    else
                    {
                        tv_j_errorLabel.setVisibility(View.VISIBLE);
                        tv_j_errorLabel.setText("ERROR: Numbers are out of range, retry.");
                    }
                }
                catch (NumberFormatException e)
                {
                    tv_j_errorLabel.setVisibility(View.VISIBLE);
                    tv_j_errorLabel.setText("ERROR: Numbers + decimals for age & GPA.");
                }
            }
        }
    }
    private void clearEntries()
    {
        //Cleans the text boxes
        et_j_uName.setText("");
        et_j_fname.setText("");
        et_j_eName.setText("");
        et_j_lname.setText("");
        et_j_age.setText("");
        et_j_gpa.setText("");
        sp_j_major.setSelection(0);
    }
}