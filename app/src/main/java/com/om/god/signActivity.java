package com.om.god;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class signActivity extends AppCompatActivity {

    EditText username,password,repassword;
    Button resisterobj,already;
    DBHelper1 db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign);

        username=findViewById(R.id.username);
        password=findViewById(R.id.password);
        repassword=findViewById(R.id.repassword);
        resisterobj=findViewById(R.id.resister);
        db=new DBHelper1(this);



        resisterobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user=username.getText().toString();
                String pass=password.getText().toString();
                String repass=repassword.getText().toString();

                if(TextUtils.isEmpty(user)||TextUtils.isEmpty(pass)||TextUtils.isEmpty(repass)){
                    Toast.makeText(signActivity.this, "All fields required", Toast.LENGTH_SHORT).show();
                }
                else{
                    if(pass.equals(repass)){
                        Boolean checkuser=db.checkusername(user);
                        if(checkuser==false){
                            Boolean insert=db.insertData(user,pass);
                            if(insert==true){
                                Toast.makeText(signActivity.this, "Registered Successfully", Toast.LENGTH_SHORT).show();
                                Intent intent=new Intent(getApplicationContext(),loginActivity.class);
                                startActivity(intent);
                                username.setText("");
                                password.setText("");
                                repassword.setText("");
                            }
                            else{
                                Toast.makeText(signActivity.this, "enter valid username and password", Toast.LENGTH_SHORT).show();
                            }
                        }else {
                            Toast.makeText(signActivity.this, "User already exists", Toast.LENGTH_SHORT).show();
                        }
                    }else {
                        Toast.makeText(signActivity.this, "Password are not Matching", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}