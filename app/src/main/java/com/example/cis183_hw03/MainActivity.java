//Name: David Sargent
//Date: 11/26/26 - Thanksgiving!! TURKEY DAY
//Desc: Main activity, manages the list + buttons to add + update + details
package com.example.cis183_hw03;

import android.content.Intent;
import android.os.Bundle;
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
import java.util.List;

public class MainActivity extends AppCompatActivity {
    Button btn_j_addStudent;
    Button btn_j_addMajor;
    ListView lv_j_studentList;
    Button btn_j_search;
    DatabaseHelper db;
    StudentAdapter sAdapter;
    ArrayList<Student> studentList;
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
        //GUI
        btn_j_addMajor = findViewById(R.id.btn_main_addMajor);
        btn_j_addStudent = findViewById(R.id.btn_main_addStudent);
        lv_j_studentList = findViewById(R.id.lv_v_studentList);
        btn_j_search = findViewById(R.id.btn_main_search);

        //Init db helper
        db = new DatabaseHelper(this);
        //Run the init tables
        db.initAllTables();
        if(db.countRecordsFromTable((db.getStudentsTableName())) > 0)
        {
            studentList = new ArrayList<>(db.getAllStudents());
        }
        else
        {
            studentList = new ArrayList<>();
        }
        sAdapter = new StudentAdapter(this, studentList);
        lv_j_studentList.setAdapter(sAdapter);

        allListenerEvents();
    }
    private void allListenerEvents()
    {
        btn_j_addStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                //Make sure new Intent is init for Activities
                SessionData.setReferenceStudent(null);
                startActivity(new Intent(MainActivity.this, EditStudent.class));
            }
        });
        btn_j_addMajor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                //Major intent
                startActivity(new Intent(MainActivity.this, AddMajor.class));
            }
        });
        btn_j_search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Search Intent
                startActivity(new Intent(MainActivity.this, Search.class));
            }
        });
        lv_j_studentList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Student choice =  studentList.get(position);
                //Push choice to SessionData
                SessionData.setReferenceStudent(choice);
                //Launch EditStudent
                startActivity(new Intent(MainActivity.this, EditStudent.class));
            }
        });
        lv_j_studentList.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                //Delete from DB
                Student choice = studentList.get(position);
                db.deleteStudent(choice.getuName());

                //Inform Parent & Adapter
                studentList.remove(position);
                sAdapter.notifyDataSetChanged();

                return true;
            }
        });
    }
}