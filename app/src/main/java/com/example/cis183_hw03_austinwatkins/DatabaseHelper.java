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
        db.execSQL("CREATE TABLE " + students_table_name + " (username varchar(50), fname varchar(50), lname varchar(50), email varchar(50), major varchar(50), age int, gpa double(50));");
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
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, major, gpa) VALUES ('AGWatkins04', 'Austin', 'Watkins', 'agwatkins04@gmail.com', 21, 'Computer Science', 3.4)");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, major, gpa) VALUES ('BIGjoel89', 'Joel', 'Magquire', 'biggiejoel@gmail.com', 29, 'Mathmatics', 1.2)");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, major, gpa) VALUES ('EasterBunny', 'Jeresmy', 'Fitzgerald', 'biter87@gmail.com', 22, 'Economics', 2.2)");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, major, gpa) VALUES ('DayJobJanator', 'Mike', 'Schmitt', 'odormaster85@gmail.com', 19, 'Chemistry', 3.9)");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, major, gpa) VALUES ('EVILWIZARD4', 'Evil', 'Wizard', 'castmaster@evilwizard.net', 9623, 'Necromany', 84.2)");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, major, gpa) VALUES ('WatcherInTheDank', 'Mike', 'ONiell', 'cordless@gmail.com', 29, 'Cooking', 3.4)");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, major, gpa) VALUES ('HighJumper', 'Luigi', 'Mario', 'littlebrother@gmail.com', 40, 'Plumbing', 4.4)");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, major, gpa) VALUES ('EZSHROOMS19', 'Mario', 'Mario', 'bigbrother@gmail.com', 37, 'Plumbing', 4.5)");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, major, gpa) VALUES ('Sinatra1059', 'Ron', 'Hogson', 'rhog87@gmail.com', 140, 'Computer Science', 0.2)");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, major, gpa) VALUES ('JumpKICK', 'Erika', 'Hogson', 'ehog87@gmail.com', 12, 'Mathmatics', 80.7)");
            db.execSQL("INSERT INTO " + students_table_name + " (username, fname, lname, email, age, major, gpa) VALUES ('Sinatra1059', 'Frank', 'Hogson', 'fhog87@gmail.com', 293, 'History', 49.2)");
            db.close();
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
            db.execSQL("INSERT INTO " + majors_table_name + " (majorName, majorPrefix) VALUES ('Plumbing', 'PLM');");
            db.execSQL("INSERT INTO " + majors_table_name + " (majorName, majorPrefix) VALUES ('History', 'HIS');");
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
        String insertStudent = "INSERT INTO " + students_table_name + " (username, fname, lname, email, major, age, gpa) VALUES ('" + s.getUsername() + "','" + s.getFname() + "','" + s.getLname() + "','"  + s.getEmail() + "','" + s.getMajor() + "', '" + s.getAge() + "','"  + s.getGpa() + "');";
        db.execSQL(insertStudent);
        db.close();
    }
    public void addMajorToDB(Major m)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        String insertMajor = "INSERT INTO " + majors_table_name + " (majorName, majorPrefix) VALUES ('" + m.getName() + "','" + m.getPrefix() + "');";
        db.execSQL(insertMajor);
        db.close();
    }

    public void searchForStudent(int id, String name, String email, int major) {

    }

    public ArrayList<Student> getAllStudentData()
    {
        String query = "SELECT * FROM " + students_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, null);
        ArrayList<Student> studentSaus = new ArrayList<>();

        if(cursor.moveToFirst())
        {
            do
            {
                Student eep = new Student();
                eep.setUsername(cursor.getString(cursor.getColumnIndexOrThrow("username")));
                eep.setFname(cursor.getString(cursor.getColumnIndexOrThrow("fname")));
                eep.setLname(cursor.getString(cursor.getColumnIndexOrThrow("lname")));
                eep.setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")));
                eep.setMajor(cursor.getString(cursor.getColumnIndexOrThrow("major")));
                eep.setAge(cursor.getInt(cursor.getColumnIndexOrThrow("age")));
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
                String nameCheck = cursor.getString(cursor.getColumnIndexOrThrow("majorName"));
                if(name.equals(nameCheck))
                {
                    pos = Integer.parseInt(cursor.getString(cursor.getColumnIndexOrThrow("majorId")));
                }
            }
            while(cursor.moveToNext());
        }
        db.close();
        return pos - 1;
    }

    public void updateStudent(Student s)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        //values.put("username", s.getUsername());
        String username = s.getUsername();
        values.put("fname", s.getFname());
        values.put("lname", s.getLname());
        values.put("email", s.getEmail());
        values.put("major", s.getMajor());
        values.put("gpa", s.getGpa());
        values.put("age", s.getAge());

        String whereClause = "username = ?";
        String[] whereArgs = { username };
        //db.update("students", values, whereClause, whereArgs);
        db.update(students_table_name, values, whereClause, whereArgs);
    }

    public ArrayList<Student> findUsersGivenCriteria(String username, String fname, String lname, String email, int age, String major, double gpaRange)
    {
        ArrayList<Student> listUsers = new ArrayList<>();

        String selectStatement = "SELECT userId FROM " + students_table_name + " WHERE ";

        if(username.isEmpty())
        {
            selectStatement += "username is not null and ";
        }
        else
        {
            selectStatement += "username = '" + username + "' and ";
        }
        if(fname.isEmpty())
        {
            selectStatement += "fname is not null and ";
        }
        else
        {
            selectStatement += "fname = '" + fname + "' and ";
        }
        if(lname.isEmpty())
        {
            selectStatement += "lname is not null and ";
        }
        else
        {
            selectStatement += "lname = '" + lname + "' and ";
        }
        if(email.isEmpty())
        {
            selectStatement += "email is not null and ";
        }
        else
        {
            selectStatement += "email = '" + email + "' and ";
        }
        if(major.isEmpty())
        {
            selectStatement += "major is not null and ";
        }
        else
        {
            selectStatement += "major = '" + major + "' and ";
        }
        //RANGES
        //  0: anything below 0;
        //  1: anything above 0 and equals 1
        //  2: anything above 1 and equals 2;
        //  3: anything above 2 and equals 3;
        //  4: anything above 3 and equals 4;
        //  5: anything above 4;
        if (gpaRange == 0)
        {
            selectStatement += "gpa <= 0 ;";

        }
        if (gpaRange == 1)
        {
            selectStatement += "gpa <= 1 and gpa > 0;";
        }
        if (gpaRange == 2)
        {
            selectStatement += "gpa <= 2 and gpa > 1;";
        }
        if (gpaRange == 3)
        {
            selectStatement += "gpa <= 3 and gpa > 2;";
        }
        if (gpaRange == 4)
        {
            selectStatement += "gpa <= 5 and gpa > 0;";
        }
        if (gpaRange == 5)
        {
            selectStatement += "gpa > 5;";
        }
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectStatement, null);

        if(cursor.moveToFirst())
        {
            do
            {
                Student eep = new Student();
                eep.setUsername(cursor.getString(cursor.getColumnIndexOrThrow("username")));
                eep.setFname(cursor.getString(cursor.getColumnIndexOrThrow("fname")));
                eep.setLname(cursor.getString(cursor.getColumnIndexOrThrow("lname")));
                eep.setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")));
                eep.setMajor(cursor.getString(cursor.getColumnIndexOrThrow("major")));
                eep.setAge(cursor.getInt(cursor.getColumnIndexOrThrow("age")));
                eep.setGpa(cursor.getDouble(cursor.getColumnIndexOrThrow("gpa")));
                listUsers.add(eep);
            }
            while(cursor.moveToNext());
        }


        return listUsers;
    }
    public void delete(Student s)
    {
        String usernameKey = s.getUsername();
        SQLiteDatabase db = this.getWritableDatabase();


        String whereClause = "username = ?";
        String[] whereArgs = { usernameKey };

        db.delete(students_table_name, whereClause, whereArgs);
        db.close();
    }

    public ArrayList<String> getAllUsernames()
    {
        ArrayList<String> usernames = new ArrayList<>();

        String query = "SELECT * FROM " + students_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, null);

        if(cursor.moveToFirst())
        {
            do
            {
                String eep;
                eep = (cursor.getString(cursor.getColumnIndexOrThrow("username")));
                usernames.add(eep);
            }
            while(cursor.moveToNext());
        }
        db.close();

        return usernames;
    }
}