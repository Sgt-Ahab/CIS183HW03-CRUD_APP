//Name: David Sargent
//Date: 11/26/26 - Thanksgiving!! TURKEY DAY
//Desc: Since we aren't logging in, we can use SessionData as a reference point of
//      what is being edited/reference in ListView.
package com.example.cis183_hw03;

public class SessionData
{
    private static Student referenceStudent;
    public static Student getReferenceStudent()
    {
        return referenceStudent;
    }
    public static void setReferenceStudent(Student referenceStudent)
    {
        SessionData.referenceStudent = referenceStudent;
    }
}
