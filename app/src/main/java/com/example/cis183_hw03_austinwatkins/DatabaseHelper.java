package com.example.cis183_hw03_austinwatkins;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.provider.ContactsContract;
import android.util.Log;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String database_name = "Students.db";
    private static final String students_table_name = "Students";
    public static final String majors_table_name = "Majors";

    public String getMajors_table_name()
    {
        return majors_table_name;
    }
    public DatabaseHelper(Context c) {
        //this creates the database
        super(c, database_name, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + students_table_name + " (userId integer primary key autoincrement not null, name varchar(50), email varchar(50), major varchar(50), gpa double(50));");
        db.execSQL("CREATE TABLE " + majors_table_name + " (majorId integer primary key autoincrement not null, majorName varchar(50), majorPrefix varchar(10));");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + students_table_name + ";");
        db.execSQL("DROP TABLE IF EXISTS " + majors_table_name + ";");

        onCreate(db);
    }

    public String getStudentTableName() {
        return students_table_name;
    }

    public String getMajorTableName() {
        return majors_table_name;
    }

    public void initAllTables()
    {
        initStudents();
        initMajors();
    }

    private void initStudents() {
        if (countRecordsFromTable(students_table_name) == 0) {
            SQLiteDatabase db = this.getWritableDatabase();

            db.execSQL("INSERT INTO " + students_table_name + " (name, email, major, gpa) VALUES ('Austin Watkins', 'agwatkins04@gmail.com', 'Computer Science', 3.4)");
            db.execSQL("INSERT INTO " + students_table_name + " (name, email, major, gpa) VALUES ('Chris ONeil', 'gremlin@gmail.com', 'Audio', 2.1)");
            db.execSQL("INSERT INTO " + students_table_name + " (name, email, major, gpa) VALUES ('Zach Hadel', 'goblin@gmail.com', 'Animation', 5)");
            db.execSQL("INSERT INTO " + students_table_name + " (name, email, major, gpa) VALUES ('Corey Spazkid', 'nightmare@gmail.com', 'Animation', 1.2)");
            db.execSQL("INSERT INTO " + students_table_name + " (name, email, major, gpa) VALUES ('Johnny Utah', 'cops@gmail.com', 'Arts', 15)");
            db.execSQL("INSERT INTO " + students_table_name + " (name, email, major, gpa) VALUES ('Tomar Moto', 'tony@gmail.com', 'VoiceActing', 3.9)");
            db.execSQL("INSERT INTO " + students_table_name + " (name, email, major, gpa) VALUES ('Lyle Wrath', '2009thegame@gmail.com', 'VoiceActing', 11.1)");
        }
    }

    public void initMajors() {
        if (countRecordsFromTable(majors_table_name) == 0) {
            SQLiteDatabase db = this.getWritableDatabase();

            db.execSQL("INSERT INTO " + majors_table_name + " (majorName, majorPrefix) VALUES ('Computer Science', 'CIS');");
            db.execSQL("INSERT INTO " + majors_table_name + " (majorName, majorPrefix) VALUES ('Mathmatics', 'MATH');");
            db.execSQL("INSERT INTO " + majors_table_name + " (majorName, majorPrefix) VALUES ('Chemistry', 'CHEM');");
            db.execSQL("INSERT INTO " + majors_table_name + " (majorName, majorPrefix) VALUES ('Necromancy', 'NEC');");
            db.execSQL("INSERT INTO " + majors_table_name + " (majorName, majorPrefix) VALUES ('Economics', 'ECON');");
            db.execSQL("INSERT INTO " + majors_table_name + " (majorName, majorPrefix) VALUES ('Cooking', 'COOK');");
            db.close();
        }
    }

    public int countRecordsFromTable(String tableName) {
        SQLiteDatabase db = this.getReadableDatabase();

        int numRows = (int) DatabaseUtils.queryNumEntries(db, tableName);

        db.close();

        return numRows;
    }

//    public void getAllUserDataGivenId(int userId) {
//        if (userIdExists(userId)) {
//            User loggedUser = new User();
//
//            String selectAll = "SELECT * FROM " + students_table_name + " WHERE userId = '" + userId + "';";
//
//            SQLiteDatabase db = this.getReadableDatabase();
//
//            Cursor cursor = db.rawQuery(selectAll, null);
//
//            if (cursor != null) {
//                cursor.moveToFirst();
//
//                loggedUser.setId(cursor.getInt(0));
//                loggedUser.setName(cursor.getString(1));
//                loggedUser.setEmail(cursor.getString(2));
//                loggedUser.setMajor(cursor.getInt(0));
//
//                SessionData.setLoggedInUser(null);
//            }
//        }
//    }

    public boolean userIdExists(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();

        String checkUserId = "SELECT count(userId) FROM " + students_table_name + " WHERE userId = '" + userId + "';";
        Cursor cursor = db.rawQuery(checkUserId, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        db.close();

        if (count != 0) {
            return true;
        } else {
            return false;
        }
    }

    public int getNumMajors() {
        int numMajors = 0;
        String selectStatement = "SELECT COUNT(userId) FROM " + majors_table_name + " WHERE userId = '" + SessionData.getLoggedInUser().getId() + "';";
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(selectStatement, null);

        if (cursor != null) {
            cursor.moveToFirst();
            numMajors = cursor.getInt(0);
        } else {
            //this would be an error, as no majors exist
            //but this will never happen because of initAllTables()
        }
        db.close();

        return numMajors;
    }

    public void addStudentToDB(Student s) {
        SQLiteDatabase db = this.getWritableDatabase();
        String insertStudent = "INSERT INTO " + students_table_name + " (name, email, major, gpa) VALUES ('" + s.getName() + "','" + s.getEmail() + "','" + s.getMajor() + "','" + s.getGpa() + "');";
        db.execSQL(insertStudent);
        db.close();
        Log.d("EEP", "Added Student to DB");
    }
    public void addMajorToDB(Major m)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        String insertMajor = "INSERT INTO " + majors_table_name + " (majorName, majorPrefix) VALUES ('" + m.getName() + "','" + m.getPrefix() + "');";
        db.execSQL(insertMajor);
        db.close();
        Log.d("EEP", "Added Major to DB");
    }

    public void searchForStudent(int id, String name, String email, int major) {

    }

    public ArrayList<Student> getAllStudentData()
    {
        //Log.d("WTF", "ghostbusetr");
        String query = "SELECT * FROM " + students_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, null);
        ArrayList<Student> studentSaus = new ArrayList<>();

        if(cursor.moveToFirst())
        {
            do
            {
                Student eep = new Student();
                eep.setName(cursor.getString(cursor.getColumnIndexOrThrow("name")));
                eep.setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")));
                eep.setMajor(cursor.getString(cursor.getColumnIndexOrThrow("major")));
                eep.setGpa(cursor.getDouble(cursor.getColumnIndexOrThrow("gpa")));
                studentSaus.add(eep);
            }
            while(cursor.moveToNext());
        }
        db.close();
        return studentSaus;
    }

    public ArrayList<Major> getAllMajorData()
    {
        String query = "SELECT * FROM " + majors_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, null);
        ArrayList<Major> majorSaus = new ArrayList<>();

        if(cursor.moveToFirst())
        {
            do
            {
                Major eep = new Major();
                eep.setName(cursor.getString(cursor.getColumnIndexOrThrow("majorName")));
                //eep.setId(cursor.getInt(cursor.getColumnIndexOrThrow("majorID")));
                eep.setPrefix(cursor.getString(cursor.getColumnIndexOrThrow("majorPrefix")));
                majorSaus.add(eep);
            }
            while(cursor.moveToNext());
        }
        db.close();
        return majorSaus;
    }

    public ArrayList<String> getAllMajorNames()
    {
        String query = "SELECT * FROM " + majors_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, null);
        ArrayList<String> list = new ArrayList<>();

        if(cursor.moveToFirst())
        {
            do
            {
                String eep;
                eep = cursor.getString(cursor.getColumnIndexOrThrow("majorName"));
                list.add(eep);
            }
            while(cursor.moveToNext());
        }
        db.close();
        return list;
    }

    public int findMajorID(String name)
    {
        int pos = 1000000;
        String query = "SELECT * FROM " + majors_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, null);
        if(cursor.moveToFirst())
        {
            do
            {
                if(name == cursor.getString(cursor.getColumnIndexOrThrow("majorName")))
                {
                    pos = Integer.parseInt(cursor.getString(cursor.getColumnIndexOrThrow("majorID")));
                }
            }
            while(cursor.moveToNext());
        }
        db.close();
        return pos;
    }

    public void updateStudent(int id, Student s)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", s.getName());
        values.put("email", s.getEmail());
        values.put("major", s.getMajor());
        values.put("gpa", s.getGpa());
    }

    public ArrayList<Integer> findUsersGivenCriteria(String name, String email, String username, String major, double gpa)
    {
        ArrayList<Integer> listUsers = new ArrayList<>();

        String selectStatement = "SELECT userId FROM " + students_table_name + " WHERE ";

        if(name.isEmpty())
        {
            selectStatement += "name is not null and ";
        }
        else
        {
            selectStatement += "name = '" + name + "' and ";
        }

        if(email.isEmpty())
        {
            selectStatement += "email is not null;";
        }
        else
        {
            selectStatement += "email = '" + email + "';";
        }

        if(username.isEmpty())
        {
            selectStatement += "username is not null;";
        }
        else
        {
            selectStatement += "username = '" + username + "';";
        }

        if(major.isEmpty())
        {
            selectStatement += "major is not null;";
        }
        else
        {
            selectStatement += "major = '" + major + "';";
        }
//        if(gpa != null)
//        {
//            selectStatement += "lname is not null;";
//        }
//        else
//        {
//            selectStatement += "lname = '" + l + "';";
//        }

        return listUsers;
    }
    public void delete(Student s)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ArrayList<Student> eep = getAllStudentData();

        
        String query = "SELECT * FROM " + students_table_name + ";";
        Cursor cursor = db.rawQuery(query, null);

    }
}