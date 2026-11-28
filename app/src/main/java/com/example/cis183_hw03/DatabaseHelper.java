//Name: David Sargent
//Date: 11/26/26 - Thanksgiving!! TURKEY DAY
//Desc: Database Helper, manages our DB tables + Queries
//MAKE SURE YOU FORMULATE EMAIL + UNAME FUNCTIONS FOR WRITES ON DB <- Within the for-loop;
//User enters own uname & email!
//CHECKBOX WHEN DONE ----> [X]
package com.example.cis183_hw03;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.Random;

public class DatabaseHelper extends SQLiteOpenHelper
{
    //Long haul, init tables, adding to those tables, removing, and updating
    //--IF DB.READ/WRITE-ABLE -> CLOSE IT
    //Keep it static for the name
    private static final String database_name = "College.db";
    private static final String students_table_name = "Students";
    private static final String majors_table_name = "Majors";
    //Init the DB Helper within its context
    public DatabaseHelper(Context c)
    {
        //Change Version Number if issues arise
        //CURRENT VERSION NUMBER: 3; 1| .toLowerCase second For insert; 2| Halved DummyData for ScrollTime
        super(c, database_name, null, 3);
    }
    @Override
    public void onCreate(SQLiteDatabase db)
    {
        //Init Tables
        //STUDENT: PK|uname, fname, lname, email, age, gpa, FK|Major
        //MAJOR: PK|majorId, mName, mPrefix
        //Many to One; Since many students one major
        String studentTableCreate = "CREATE TABLE " + students_table_name + " (uName varchar(50) primary key not null, fname varchar(50), lname varchar(50), email varchar(50), age integer not null, gpa real not null, majorId integer not null, foreign key (majorId) references ";
        studentTableCreate += majors_table_name + " (majorId));";
        //Since student references major, make major table then student
        String majorTableCreate = "CREATE TABLE " + majors_table_name + " (majorId integer primary key autoincrement not null, mname varchar(50), mprefix varchar(10));";
        db.execSQL(majorTableCreate);
        db.execSQL(studentTableCreate);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        //Delete tables if they exist
        String dropCommand = "DROP TABLE IF EXISTS ";
        String dropStudent = dropCommand + students_table_name + ";";
        String dropMajor = dropCommand + majors_table_name + ";";
        db.execSQL(dropStudent);
        db.execSQL(dropMajor);

        //Recreate the tables
        onCreate(db);
    }
    public String getStudentsTableName(){return students_table_name;}
    public String getMajorsTableName(){return majors_table_name;}
    //Init the tables with dummy data
    public void initAllTables()
    {
        initMajors();
        initStudents();
    }
    //These are Dummy data functions
    private void initMajors()
    {
        //Create our Mock Majors [Max 10 Chars]:
        //ART-BRUSH | CIS-C++ | CIS-ASM | ART-DIGI
        //MATH-BASIC | MATH-ALGO | MATH-GEOM | SCI-PHYS
        //SCI-CHEM | GEN-ED
        //baseString <- immutable, + dynamicString -> SQL values
        String baseString = "INSERT INTO " + majors_table_name + " (mname, mprefix) VALUES ";
        String[] majorNames = {"Art Brush", "C++ Programmer", "Assembly Debugger", "Digital Art",
                "Basic Math", "Algorithmic Math", "Geometric Math", "Physics", "Chemistry", "General Education"};
        String[] majorPrefixes = {"ART-BRUSH", "CIS-C++" ,"CIS-ASM", "ART-DIGI",
                "MATH-BASIC", "MATH-ALGO",  "MATH-GEOM",  "SCI-PHYS", "SCI-CHEM", "GEN-ED"};
        if(countRecordsFromTable(majors_table_name) == 0)
        {
            //Init writeable Db
            SQLiteDatabase db = this.getWritableDatabase();
            //Write in a for loop >:)
            for(int i = 0; i < majorNames.length; i++)
            {
                db.execSQL(baseString + "('"+ majorNames[i] + "', '" + majorPrefixes[i] + "');");
            }
            db.close();
        }
    }
    private void initStudents()
    {
        //Use a for loop to generate a large data pool; Two large name arrays, swap for double use
        //UName, FName, LName, email, age, gpa, majorId[random between 1 - 10]
        //UName = mcccstudent+fname[0]+Lname+i
        //Email = fname[0]+lname@mccc.edu
        //Age = random array of age groups
        //GPA = random array of GPAs OR double random? <- Arrays
        String baseuName = "mcccstudent";
        String baseEName = "";
        String SqlSpace = "', '";
        String[] fNames = {"Jeff", "George", "Marla", "Harold", "Jenkins", "Todd", "David", "Mark"};
        String[] lNames = {"Bridges", "Marlin", "Harold", "Marquette", "Wilson", "Awntum", "Hurley", "Sargent"};
        int[] ages = {20, 24, 28, 44, 34, 66, 25, 48, 18, 33, 37, 26};
        double[] gpas = {3.4, 3.7, 2.2, 2.4, 1.8, 3.0, 2.8};
        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        String baseString = "INSERT INTO " + students_table_name + " (uname, fname, lname, email, age, gpa, majorId) VALUES ('";
        //Run two for loops after if-check, one for fNames size, then lNames, two pools, is two uses
        if(countRecordsFromTable(students_table_name) == 0)
        {
            SQLiteDatabase db = this.getWritableDatabase();
            Random rand = new Random();
            //Twin for loop, makes 20 students, flips our data to make it use-case
            for(int i = 0; i < fNames.length; i++) {
                //Local the Strings since they're different
                //baseEName can stay the same since it is changed
                String uName1 = baseuName + fNames[i].charAt(0) + lNames[i] + (i + 1);
                baseEName = fNames[i].charAt(0) + lNames[i] + "@mccc.edu";
                db.execSQL(baseString + uName1.toLowerCase() + SqlSpace + fNames[i] + SqlSpace + lNames[i] + SqlSpace + baseEName + SqlSpace + ages[rand.nextInt(ages.length)] + SqlSpace + gpas[rand.nextInt(gpas.length)] + SqlSpace + nums[rand.nextInt(nums.length)] + "');");
                //String uName2 = baseuName + lNames[i].charAt(0) + fNames[i] + (i + 1);
                //baseEName = lNames[i].charAt(0) + fNames[i] + "@mccc.edu";
                //db.execSQL(baseString + uName2.toLowerCase() + SqlSpace + lNames[i] + SqlSpace + fNames[i] + SqlSpace + baseEName + SqlSpace + ages[rand.nextInt(ages.length)] + SqlSpace + gpas[rand.nextInt(gpas.length)] + SqlSpace + nums[rand.nextInt(nums.length)] + "');");
            }
            db.close();
        }
    }
    //These are QueryFunctions
    public int countRecordsFromTable(String tableName)
    {
        //Get an instance of a READABLE database
        //We only want readable to prevent unneccessary tampering with the DB
        SQLiteDatabase db = this.getReadableDatabase();
        //Count the entries in the table
        //Use Built-in function
        int numRows = (int) DatabaseUtils.queryNumEntries(db, tableName);

        //Close the DB for function
        db.close();
        return numRows;
    }
    public void getAllStudentDataGivenUName(String u)
    {
        //Check and ensure the Username exists
        if(UsernameExists(u))
        {
            //Gather the info, and make this person the ReferenceStudent
            //(For Details / Updating
            Student s = new Student();
            //Query to saturate the data
            String selectAll = "SELECT *  FROM " + students_table_name + " WHERE uname = '" + u.trim().toLowerCase() + "';";
            //Readable DB
            SQLiteDatabase db = this.getReadableDatabase();
            Cursor cursor = db.rawQuery(selectAll, null);
            //Check the return
            if(cursor != null)
            {
                //Move to first record
                cursor.moveToFirst();
                //Parse the Record into each piece
                s.setuName(cursor.getString(0));
                s.setfName(cursor.getString(1));
                s.setlName(cursor.getString(2));
                s.setEmail(cursor.getString(3));
                s.setAge(cursor.getInt(4));
                s.setGPA(cursor.getDouble(5));
                s.setMajor(cursor.getInt(6));
                SessionData.setReferenceStudent(s);
            }
            else
            {
                SessionData.setReferenceStudent(null);
            }
            cursor.close();
            db.close();
        }
    }
    public boolean UsernameExists(String u)
    {
        //Checks the DB for Username, and returns the bool; All data is LOWERCASE
        SQLiteDatabase db = this.getReadableDatabase();
        //Check if u.trim().lowerCase() == our DB row
        //Use the COUNT query, 0 / 1 for binary check
        String checkUsername = "SELECT count(uname) FROM " + students_table_name + " WHERE uname = '" + u.trim().toLowerCase() + "';";

        //Cursor the Query
        Cursor cursor = db.rawQuery(checkUsername, null);
        //Move cursor to returned value
        cursor.moveToFirst();
        //Check the returned int
        int result = cursor.getInt(0);
        cursor.close();
        db.close();
        if(result != 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public void updateStudent(Student s)
    {
        //Parse the data, do not change uname(primary key)
        String f = s.getfName();
        String l = s.getlName();
        String e = s.getEmail();
        int a = s.getAge();
        int mId = s.getMajor();
        double g = s.getGPA();

        //Update the Student
        String updateCommand = "UPDATE " + students_table_name + " SET fname = '" + f + "', lname = '" + l + "', email = '" + e + "', age = '" + a + "', gpa = '" + g + "', majorId = '" + mId + "' WHERE uName = '" + s.getuName().toLowerCase() + "';";
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(updateCommand);
        db.close();
    }
    public ArrayList<Student> getAllStudents()
    {
        //Use this to occupy our ArrayList object for the MainActivity
        //Since we are getting All students
        ArrayList<Student> students = new ArrayList<Student>();
        String allCommand = "SELECT * FROM " + students_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(allCommand, null);
        if(cursor.moveToFirst())
        {
            //Do-While loop to add our student to the list
            do
            {
                Student s = new Student();
                s.setuName(cursor.getString(0));
                s.setfName(cursor.getString(1));
                s.setlName(cursor.getString(2));
                s.setEmail(cursor.getString(3));
                s.setAge(cursor.getInt(4));
                s.setGPA(cursor.getDouble(5));
                s.setMajor(cursor.getInt(6));
                students.add(s);
            }
            while(cursor.moveToNext());
            for(int i = 0; i < students.size(); i++)
            {
                Log.d("Student Assembling", students.get(i).getuName());
            }
        }
        cursor.close();
        db.close();

        return students;
    }
    public ArrayList<Major> getAllMajors()
    {
        //Parse Major table, wire to obj, return list
        ArrayList<Major> majors = new ArrayList<Major>();
        String allCommand = "SELECT * FROM " + majors_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(allCommand, null);
        if(cursor.moveToFirst())
        {
            do
            {
                Major m = new Major();
                m.setId(cursor.getInt(0));
                m.setmName(cursor.getString(1));
                m.setmPref(cursor.getString(2));

                majors.add(m);
            }
            while(cursor.moveToNext());
        }
        for(int i = 0; i < majors.size(); i++)
        {
            Log.d("Major Assembly", "Major Name: " + majors.get(i).getmName());
        }
        cursor.close();
        db.close();
        return majors;
    }
    public void addStudent(Student s)
    {
        //Add student, parsing its details and adding to DB
        //Clean the uname pre insertion
        s.setuName(s.getuName().trim().toLowerCase());
        //Post-Clean data
        String addCommand = "INSERT INTO " + students_table_name + " (uname, fname, lname, email, age, gpa, majorId) VALUES ('";
        String SQLSpace = "', '";
        String endSQL = "');";
        //Get Writeable
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(addCommand + s.getuName() + SQLSpace + s.getfName() + SQLSpace + s.getlName() + SQLSpace + s.getEmail() + SQLSpace + s.getAge() + SQLSpace + s.getGPA() + SQLSpace + s.getMajor() + endSQL);
        db.close();
    }
    public void deleteStudent(String u)
    {
        //Grab DB, clean u, pass SQL, close
        SQLiteDatabase db = this.getWritableDatabase();
        String delCommand = "DELETE FROM " + students_table_name + " WHERE uname = '" + u.trim().toLowerCase() + "';";
        db.execSQL(delCommand);
        db.close();
    }
    public boolean majorExists(String n)
    {
        //Use n.trim.lowercase within a LOWER() SQL
        SQLiteDatabase db = this.getReadableDatabase();
        String checkMajors = "SELECT count(mname) FROM " + majors_table_name + " WHERE LOWER(mname) = '" + n.trim().toLowerCase() + "';";
        //Queries need a null for selectArgs
        Cursor cursor = db.rawQuery(checkMajors, null);
        cursor.moveToFirst();
        //Check the returned int
        int result = cursor.getInt(0);
        cursor.close();
        db.close();
        if(result != 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public void addMajor(Major m)
    {
        //Insert the Major into the DB
        SQLiteDatabase db = this.getWritableDatabase();
        String insertMajor = "INSERT INTO " + majors_table_name + " (mname, mprefix) VALUES ('";
        String SQLSpace = "' ,'";
        String endSQL = "');";
        db.execSQL(insertMajor + m.getmName() + SQLSpace + m.getmPref() + endSQL);
        db.close();
    }
    public ArrayList<Student> searchDataBase(String fname, String lname ,String uName, int mId, Double minGPA, Double maxGPA)
    {
        //SQL call using checks if empty to expand the dynamic SQL
        String searchCommand = "SELECT * FROM " + students_table_name + " WHERE 1=1";
        if(fname != null && !fname.trim().isEmpty())
        {
            searchCommand += " AND LOWER(fname) LIKE '%" + fname.trim().toLowerCase() + "%'";
        }
        if( lname != null && !lname.trim().isEmpty())
        {
            searchCommand += " AND LOWER(lname) LIKE '%" + lname.trim().toLowerCase() + "%'";
        }
        if(uName != null && !uName.trim().isEmpty())
        {
            searchCommand += " AND LOWER(uname) LIKE '%" + uName.trim().toLowerCase() + "%'";
        }
        if(mId > 0)
        {
            searchCommand += " AND majorId = " + mId;
        }
        if(minGPA != null)
        {
            searchCommand += " AND gpa >= " + minGPA;
        }
        if(maxGPA != null)
        {
            searchCommand += " AND gpa <= " + maxGPA;
        }
        searchCommand += ";";
        Log.d("Search Command Print", searchCommand);
        ArrayList<Student> searchResult = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery(searchCommand, null);
        if(c.moveToFirst())
        {
            //Parse the cursor
            do
            {
                Student s = new Student();
                s.setuName(c.getString(0));
                s.setfName(c.getString(1));
                s.setlName(c.getString(2));
                s.setEmail(c.getString(3));
                s.setAge(c.getInt(4));
                s.setGPA(c.getDouble(5));
                s.setMajor(c.getInt(6));
                searchResult.add(s);
            }
            while(c.moveToNext());
        }
        c.close();
        db.close();
        return searchResult;
    }
}
