package com.om.god;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

public class QuriesActivity extends AppCompatActivity {

    ListView queobj;
    Button testobj;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quries);

        queobj=findViewById(R.id.que);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL QUERIES","* MYSQL CONSTARINTS","* MYSQL INSERT RECORD","* MYSQL UPDATE RECORD",
        "* MYSQL DELETE RECORD","* MYSQL SELECT RECORD","* MYSQL REPLACE","* INSERT ON DELETE KEY UPDATE",
        "* MYSQL INSERT IGNORE","* INSERT INTO SELECT",""};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        queobj.setAdapter(adapter);

        queobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                   if(position==0){
                       Intent obj=new Intent(QuriesActivity.this,QuerieActivity.class);
                       startActivity(obj);
                   } else if (position==1) {
                       Intent obj=new Intent(QuriesActivity.this, ConstriantActivity.class);
                       startActivity(obj);
                   } else if (position==2) {
                       Intent obj=new Intent(QuriesActivity.this, InsertRecActivity.class);
                       startActivity(obj);
                   } else if (position==3) {
                       Intent obj=new Intent(QuriesActivity.this, UpdateRecActivity.class);
                       startActivity(obj);
                   } else if (position==4) {
                       Intent obj=new Intent(QuriesActivity.this, DelRecActivity.class);
                       startActivity(obj);
                   } else if (position==5) {
                       Intent obj=new Intent(QuriesActivity.this, SelRecActivity.class);
                       startActivity(obj);
                   } else if (position==6) {
                       Intent obj=new Intent(QuriesActivity.this, ReplaceActivity.class);
                       startActivity(obj);
                   } else if (position==7) {
                       Intent obj=new Intent(QuriesActivity.this, InsKeyActivity.class);
                       startActivity(obj);
                   } else if (position==8) {
                       Intent obj=new Intent(QuriesActivity.this, IgnoreInsActivity.class);
                       startActivity(obj);
                   } else if (position==9) {
                       Intent obj=new Intent(QuriesActivity.this, SelectInsActivity.class);
                       startActivity(obj);
                   }
            }
        });
        testobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(QuriesActivity.this,QueriestestActivity.class);
                startActivity(intent);
            }
        });
    }
}