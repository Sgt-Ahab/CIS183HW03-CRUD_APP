//Name: David Sargent
//Date: 11/26/26 - Thanksgiving!! TURKEY DAY
//Desc: Student Object handler for List view, returns Student fName, lName, uName
package com.example.cis183_hw03;

import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class StudentAdapter extends BaseAdapter
{
    //Managing and handling the Object for the ListView
    Context context;
    ArrayList<Student> listofStudents;

    public StudentAdapter(Context c, ArrayList<Student> sl)
    {
        context = c;
        listofStudents = sl;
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
            convertView = mInflater.inflate(R.layout.studentlistviewcell, null);
        }

        //GUI elemets
        TextView fNameText = convertView.findViewById(R.id.tv_v_cell_fname);
        TextView lNameText = convertView.findViewById(R.id.tv_v_cell_lname);
        TextView uNameText = convertView.findViewById(R.id.tv_v_cell_uname);

        //Gather data, then saturate the fields
        Student s = listofStudents.get(pos);

        //Saturate the GUI
        fNameText.setText(s.getfName());
        lNameText.setText(s.getlName());
        uNameText.setText(s.getuName());

        return convertView;
    }

}
