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

public class keyActivity extends AppCompatActivity {

    ListView keyobj;
    Button testobj;

    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_key);

        keyobj=findViewById(R.id.key);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL UNIQUE KEY","* MYSQL PRIMARY KEY","* MYSQL FOREIGN KEY","* MYSQL COMPOSITE KEY",""};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        keyobj.setAdapter(adapter);

        keyobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(position==0){
                    Intent obj=new Intent(keyActivity.this,UniqueActivity.class);
                    startActivity(obj);
                } else if (position==1) {
                    Intent obj=new Intent(keyActivity.this,primaryActivity.class);
                    startActivity(obj);
                } else if (position==2) {
                    Intent obj=new Intent(keyActivity.this, ForeignActivity.class);
                    startActivity(obj);
                } else if (position==3) {
                    Intent obj=new Intent(keyActivity.this, CompositeActivity.class);
                    startActivity(obj);
                }
            }
        });
        testobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(keyActivity.this, keytestActivity.class);
                startActivity(intent);
            }
        });
    }
}