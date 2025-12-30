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

public class privillegeActivity extends AppCompatActivity {

    ListView priobj;
    Button testobj;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_privillege);

        priobj=findViewById(R.id.pri);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL GRANT PRIVILEGE","* MYSQL REVOKE PRIVILEGE",""};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        priobj.setAdapter(adapter);

        priobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (position==0){
                    Intent obj=new Intent(privillegeActivity.this, grantActivity.class);
                    startActivity(obj);
                } else if (position==1) {
                    Intent obj=new Intent(privillegeActivity.this,revokeActivity.class);
                    startActivity(obj);
                }
            }
        });
        testobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(privillegeActivity.this,priviitestActivity.class);
                startActivity(intent);
            }
        });
    }
}