//Name: David Sargent
//Date: 11/27/26 - POST-TURKEY DAY
//Desc: SearchAdapter, manages the Student and Major end for the Search Activity
package com.example.cis183_hw03;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;

public class SearchAdapter extends BaseAdapter
{
    //Managing and handling the Object for the ListView
    Context context;
    ArrayList<Student> listofStudents;
    HashMap<Integer, Major> majorMap;
    public SearchAdapter(Context c, ArrayList<Student> sl, ArrayList<Major> ml)
    {
        context = c;
        listofStudents = sl;
        majorMap = new HashMap<>();
        for(int i = 0; i < ml.size(); i++)
        {
            //Map to the Hash Map
            majorMap.put(ml.get(i).getId(), ml.get(i));
        }
    }
    //Utility Functions
    @Override
    public  int getCount(){return listofStudents.size();}
    @Override
    public Object getItem(int pos){return listofStudents.get(pos);}
    @Override
    public long getItemId(int pos){return pos;}
    @Override
    public View getView(int pos, View convertView, ViewGroup parent)
    {
        if(convertView == null)
        {
            //Inflate the layout, and get our cell
            LayoutInflater mInflater = (LayoutInflater) context.getSystemService(MainActivity.LAYOUT_INFLATER_SERVICE);
            convertView = mInflater.inflate(R.layout.activity_search_cell, null);
        }

        //GUI elemets
        TextView fNameText = convertView.findViewById(R.id.tv_v_sCell_fname);
        TextView lNameText = convertView.findViewById(R.id.tv_v_sCell_lname);
        TextView uNameText = convertView.findViewById(R.id.tv_v_sCell_uName);
        TextView emailText = convertView.findViewById(R.id.tv_v_sCell_email);
        TextView ageText = convertView.findViewById(R.id.tv_v_sCell_age);
        TextView gpaText = convertView.findViewById(R.id.tv_v_sCell_gpa);
        TextView majorText = convertView.findViewById(R.id.tv_v_sCell_major);

        //Gather data, then saturate the fields
        Student s = listofStudents.get(pos);

        //Saturate the GUI
        fNameText.setText(s.getfName());
        lNameText.setText(s.getlName());
        uNameText.setText(s.getuName());
        emailText.setText(s.getEmail());
        ageText.setText(String.valueOf(s.getAge()));
        gpaText.setText(String.valueOf(s.getGPA()));
        Major m = majorMap.get(s.getMajor());
        if(m != null)
        {
            majorText.setText(m.toString());
        }
        else
        {
            majorText.setText("Unknown");
        }

        return convertView;
    }
}
