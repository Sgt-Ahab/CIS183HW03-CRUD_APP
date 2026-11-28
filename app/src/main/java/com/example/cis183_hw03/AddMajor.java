//Name: David Sargent
//Date: 11/27/26 - POST-TURKEY DAY
//Desc: Add Major Activity, handles and procures the error labels
package com.example.cis183_hw03;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddMajor extends AppCompatActivity {

    TextView tv_j_error;
    EditText et_j_name;
    EditText et_j_prefix;
    Button btn_j_back;
    Button btn_j_add;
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
        tv_j_error = findViewById(R.id.tv_v_major_error);
        et_j_name = findViewById(R.id.et_v_major_name);
        et_j_prefix = findViewById(R.id.et_v_major_prefix);
        btn_j_add = findViewById(R.id.btn_v_major_add);
        btn_j_back = findViewById(R.id.btn_v_major_back);
        db = new DatabaseHelper(this);
        //Majors Add only needs to check name case
        establishListeners();
        tv_j_error.setVisibility(View.INVISIBLE);
    }
    private void establishListeners()
    {
        btn_j_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AddMajor.this, MainActivity.class));
            }
        });
        btn_j_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = et_j_name.getText().toString().trim();
                String prefix = et_j_prefix.getText().toString().trim();
                //Hierarchy: empty, name in DB, prefix <= 10; raise error
                if(!name.isEmpty() && !prefix.isEmpty())
                {
                    //Check the name major in db
                    if(!db.majorExists(name))
                    {
                        if(prefix.length() <= 10)
                        {
                            Major m = new Major();
                            m.setmName(name);
                            m.setmPref(prefix);
                            db.addMajor(m);
                            tv_j_error.setVisibility(View.INVISIBLE);
                            et_j_name.setText("");
                            et_j_prefix.setText("");
                        }
                        else
                        {
                            tv_j_error.setVisibility(View.VISIBLE);
                            tv_j_error.setText("ERROR: Prefix length too high.");
                        }
                    }
                    else
                    {
                        tv_j_error.setVisibility(View.VISIBLE);
                        tv_j_error.setText("ERROR: Major Name exists already.");
                    }
                }
                else
                {
                    tv_j_error.setVisibility(View.VISIBLE);
                    tv_j_error.setText("ERROR: Empty field detected.");
                }
            }
        });
    }
}