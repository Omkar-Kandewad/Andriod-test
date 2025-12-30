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

public class MiscActivity extends AppCompatActivity {

    ListView miscobj;
    Button testobj;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_misc);

        miscobj=findViewById(R.id.misc);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL IF()"," * MYSQL IFNULL()","* MYSQL NULLIF()","* MYSQL CASE",
        "* CHANGE COLUMN TYPE","* FIND DUPLICATE RECORD","* DELETE DUPLICATE RECORD","* MYSQL DATE AND TIME",
        "* MYSQL CAST","* MYSQL COMMENTS"," "};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        miscobj.setAdapter(adapter);

        miscobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                     if(position==0){
                         Intent obj=new Intent(MiscActivity.this, IfActivity.class);
                         startActivity(obj);
                     } else if (position==1) {
                         Intent obj=new Intent(MiscActivity.this, IfNullActivity.class);
                         startActivity(obj);
                     }else if (position==2) {
                         Intent obj=new Intent(MiscActivity.this, NullifActivity.class);
                         startActivity(obj);
                     }else if (position==3) {
                         Intent obj=new Intent(MiscActivity.this, CaseActivity.class);
                         startActivity(obj);
                     }else if (position==4) {
                         Intent obj=new Intent(MiscActivity.this, ChangecoltyActivity.class);
                         startActivity(obj);
                     }else if (position==5) {
                         Intent obj=new Intent(MiscActivity.this, FindDupliActivity.class);
                         startActivity(obj);
                     }else if (position==6) {
                         Intent obj=new Intent(MiscActivity.this, DelDupliActivity.class);
                         startActivity(obj);
                     }else if (position==7) {
                         Intent obj=new Intent(MiscActivity.this,datetimeActivity.class);
                         startActivity(obj);
                     }else if (position==8) {
                         Intent obj=new Intent(MiscActivity.this, CastActivity.class);
                         startActivity(obj);
                     }else if (position==9) {
                         Intent obj=new Intent(MiscActivity.this, CommentActivity.class);
                         startActivity(obj);
                     }
            }
        });
        testobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MiscActivity.this, MistestActivity.class);
                startActivity(intent);
            }
        });
    }
}