package com.om.god;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.health.connect.datatypes.units.Length;

import androidx.annotation.Nullable;

import com.google.android.material.textfield.TextInputLayout;

import java.util.zip.CheckedInputStream;

public class DBHelper1 extends SQLiteOpenHelper {
    public static final String DBNAME = "login.db";
    public DBHelper1(Context context){
        super(context,"login.db",null,1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS Employee(username Text,Password Interger primary key )");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists Employee");
    }
    public boolean isValidPassword(String password) {

        if (password == null) {
            return false;
        }

        // At least one uppercase letter
        boolean hasUpperCase = password.matches(".*[A-Z].*");

        // At least one lowercase letter
        boolean hasLowerCase = password.matches(".*[a-z].*");

        // At least one digit
        boolean hasNumber = password.matches(".*\\d.*");

        // At least one special character
        boolean hasSpecialChar = password.matches(".*[^a-zA-Z0-9].*");

        // Minimum length of 8 characters
        boolean hasMinimumLength = password.length() >= 8;

        // No spaces allowed
        boolean hasNoSpaces = !password.contains(" ");

        return hasUpperCase &&
                hasLowerCase &&
                hasNumber &&
                hasSpecialChar &&
                hasMinimumLength &&
                hasNoSpaces;
    }
    public boolean isValidUsername(String username) {

        if (username == null) {
            return false;
        }

        return username.matches(
                "^(?=.{3,30}$)(?![._])(?!.*[._]{2})[a-zA-Z][a-zA-Z0-9._]*[a-zA-Z0-9]$"
        );
    }
    public Boolean insertData(String username,String Password){
        SQLiteDatabase db=this.getWritableDatabase();
        ContentValues values=new ContentValues();
        if (!isValidUsername(username)) {
            return false; // Return false if the username does not meet criteria
        }
        if (!isValidPassword(Password)) {
            return false; // Return false if the password does not meet criteria
        }

        values.put("username",username.trim());
        values.put("Password",Password);

        long result = db.insert("Employee", null, values);
        return result != -1; // Return true if insert was successful
    }
    public Boolean checkusername(String username) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select * from Employee where username=?", new String[]{username});
        if (cursor.getCount() > 0) {
            return true;
        } else {
            return false;
        }
    }

    public Boolean checkusernamepass(String username,String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select * from Employee where username=? and password=?", new String[]{username,password});
        if (cursor.getCount() > 0) {
            return true;
        } else {
            return false;
        }
    }
}
