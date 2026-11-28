//Name: David Sargent
//Date: 11/26/26 - Thanksgiving!! TURKEY DAY
//Desc: Major object, serialized to be used for Student Objects + Database
package com.example.cis183_hw03;

public class Major
{
    //Major Id; Major Name = mName; Major Prefix = mPref;
    private int id;
    private String mName;
    private String mPref;

    //Constructors + Overloads
    public Major()
    {

    }
    public Major(int i, String n, String p)
    {
        id = i;
        mName = n;
        mPref = p;
    }
    //Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getmName() {
        return mName;
    }

    public void setmName(String mName) {
        this.mName = mName;
    }

    public String getmPref() {
        return mPref;
    }

    public void setmPref(String mPref) {
        this.mPref = mPref;
    }
    @Override
    public  String toString()
    {
        return mPref + " - " + mName;
    }
}
