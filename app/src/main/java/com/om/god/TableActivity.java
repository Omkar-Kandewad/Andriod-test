package com.om.god;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

public class TableActivity extends AppCompatActivity {

    ListView Tableobj;

    Button testobj;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_table);

        Tableobj=findViewById(R.id.Table);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL CREATE TABLE","* MYSQL ALTER TABLE","* MYSQL SHOW TABLE","* MYSQL TRUNCATE TABLE","* MYSQL DESCRIBE TABLE",
        "* MYSQL DROP TABLE","* MYSQL TEMPORARY TABLE","* MYSQL REPAIR TABLE","* MYSQL SHOW TABLE","* MYSQL RENAME COLUMN","* MYSQL VIEWS",""};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(),android.R.layout.simple_list_item_1,name);
        Tableobj.setAdapter(adapter);

        Tableobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(position==0)
                {
                    Intent obj=new Intent(TableActivity.this, createActivity.class);
                    startActivity(obj);
                } else if (position==1) {
                    Intent obj=new Intent(TableActivity.this,alterActivity.class);
                    startActivity(obj);
                } else if (position==2) {
                    Intent obj=new Intent(TableActivity.this, showActivity.class);
                    startActivity(obj);
                } else if (position==3) {
                    Intent obj=new Intent(TableActivity.this, trunacteActivity.class);
                    startActivity(obj);
                } else if (position==4) {
                    Intent obj=new Intent(TableActivity.this, describeActivity.class);
                    startActivity(obj);
                } else if (position==5) {
                    Intent obj=new Intent(TableActivity.this, dropActivity.class);
                    startActivity(obj);
                } else if (position==6) {
                    Intent obj=new Intent(TableActivity.this, temporaryActivity.class);
                    startActivity(obj);
                } else if (position==7) {
                    Intent obj=new Intent(TableActivity.this, repairActivity.class);
                    startActivity(obj);
                } else if (position==8) {
                    Intent obj=new Intent(TableActivity.this, showActivity.class);
                    startActivity(obj);
                } else if (position==9) {
                    Intent obj=new Intent(TableActivity.this, renameActivity.class);
                    startActivity(obj);
                } else if (position==10) {
                    Intent obj=new Intent(TableActivity.this, viewActivity.class);
                    startActivity(obj);
                }
            }
        });
       testobj.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Intent intent=new Intent(TableActivity.this, TabletestActivity.class);
               startActivity(intent);
           }
       });
    }
}