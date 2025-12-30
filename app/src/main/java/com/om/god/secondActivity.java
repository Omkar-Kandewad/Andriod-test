package com.om.god;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Notification;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.widget.Button;

import com.google.android.material.navigation.NavigationView;

public class secondActivity extends AppCompatActivity {

    Button tutoobj, mngobj, databobj, tableobj, queobj, index, clauobj,readobj,jobobj,
            priobj, condobj, joinobj, keyobj, triggerobj, funobj, miscobj,Quiztest,inter;


    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);


        tutoobj = findViewById(R.id.tuto);
        mngobj = findViewById(R.id.mng);
        databobj = findViewById(R.id.datab);
        tableobj = findViewById(R.id.table);
        queobj = findViewById(R.id.que);
        index = findViewById(R.id.ind);
        clauobj = findViewById(R.id.clau);
        priobj = findViewById(R.id.pri);
        condobj = findViewById(R.id.cond);
        joinobj = findViewById(R.id.join);
        keyobj = findViewById(R.id.key);
        triggerobj = findViewById(R.id.trigger);
        funobj = findViewById(R.id.fun);
        miscobj = findViewById(R.id.misc);
        Quiztest=findViewById(R.id.Quiz);
        readobj=findViewById(R.id.more);
        jobobj=findViewById(R.id.job);
        inter=findViewById(R.id.Inter);


        tutoobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, TutorialActivity.class);
                startActivity(obj);
            }
        });

        mngobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, ManagementActivity.class);
                startActivity(obj);
            }
        });
        databobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, DatabseActivity.class);
                startActivity(obj);
            }
        });
        tableobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, TableActivity.class);
                startActivity(obj);
            }
        });
        queobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, QuriesActivity.class);
                startActivity(obj);
            }
        });
        index.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, indexeActivity.class);
                startActivity(obj);
            }
        });
        clauobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, clausesActivity.class);
                startActivity(obj);
            }
        });
        priobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, privillegeActivity.class);
                startActivity(obj);
            }
        });
        condobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, conditionActivity.class);
                startActivity(obj);
            }
        });
        joinobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, joinActivity.class);
                startActivity(obj);
            }
        });
        keyobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, keyActivity.class);
                startActivity(obj);
            }
        });
        triggerobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, triggerActivity.class);
                startActivity(obj);
            }
        });
        funobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, functionActivity.class);
                startActivity(obj);
            }
        });
        miscobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent obj = new Intent(secondActivity.this, MiscActivity.class);
                startActivity(obj);
            }
        });
        Quiztest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(secondActivity.this,QueriestestActivity.class);
                startActivity(intent);
            }
        });
        readobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gotourl("https://www.javatpoint.com/mysql-tutorial");
            }
        });
        jobobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ggotourl("https://www.naukri.com/mysql-database-jobs");
            }
        });
        inter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                geturl("https://www.javatpoint.com/mysql-interview-questions");
            }
        });

    }
    void gotourl(String s){
        Uri uri=Uri.parse(s);
        startActivity(new Intent(Intent.ACTION_VIEW,uri));
    }
    void ggotourl(String s){
        Uri uri=Uri.parse(s);
        startActivity(new Intent(Intent.ACTION_VIEW,uri));
    }
    void geturl(String a){
        Uri uri=Uri.parse(a);
        startActivity(new Intent(Intent.ACTION_VIEW,uri));
    }
}