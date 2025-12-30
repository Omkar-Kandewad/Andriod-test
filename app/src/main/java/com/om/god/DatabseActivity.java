package com.om.god;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

public class DatabseActivity extends AppCompatActivity {

    ListView databobj;
    Button testobj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_databse);

        databobj=findViewById(R.id.datab);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL CREATE DATABSE","* MYSQL SELECT DATABASE","* MYSQL SHOW DATABASE","* MYSQL DROP DATABASE",
        "* MYSQL COPY DATABASE",""};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        databobj.setAdapter(adapter);

        databobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(position==0){
                    Intent obj=new Intent(DatabseActivity.this, DatabCreActivity.class);
                    startActivity(obj);
                } else if (position==1) {
                    Intent obj=new Intent(DatabseActivity.this, DatabSelActivity.class);
                    startActivity(obj);
                }else if (position==2) {
                    Intent obj=new Intent(DatabseActivity.this, DatabShoActivity.class);
                    startActivity(obj);
                }else if (position==3) {
                    Intent obj=new Intent(DatabseActivity.this, DatabDroActivity.class);
                    startActivity(obj);
                }else if (position==4) {
                    Intent obj=new Intent(DatabseActivity.this, DatabCopActivity.class);
                    startActivity(obj);
                }
            }
        });
        testobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(DatabseActivity.this, DBtestActivity.class);
                startActivity(intent);
            }
        });
    }
}