package com.om.god;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class loginActivity extends AppCompatActivity {
    Button loginobj;
    TextView resobj;
    EditText username,password;
    DBHelper1 db;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        username=findViewById(R.id.username);
        password=findViewById(R.id.password);
        loginobj=findViewById(R.id.signup);
        resobj=findViewById(R.id.res);
        db=new DBHelper1(this);




        loginobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                 String user=username.getText().toString();
                 String pass=password.getText().toString();

                 if(TextUtils.isEmpty(user)||TextUtils.isEmpty(pass)){
                     Toast.makeText(loginActivity.this, "All fields required", Toast.LENGTH_SHORT).show();
                 }
                 else {
                     Boolean checkuserpass=db.checkusernamepass(user,pass);
                     if(checkuserpass==true){
                         Toast.makeText(getApplicationContext(), "Login Successful", Toast.LENGTH_SHORT).show();
                         Intent intent=new Intent(getApplicationContext(),MainActivity.class);
                         startActivity(intent);
                         username.setText("");
                         password.setText("");
                     }else{
                         Toast.makeText(loginActivity.this, "Login denied", Toast.LENGTH_SHORT).show();
                     }
                 }
            }
        });
        resobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(loginActivity.this, signActivity.class);
                startActivity(intent);
            }
        });
    }

}