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

public class ManagementActivity extends AppCompatActivity {

    ListView manageobj;
    Button testobj;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_management);

        manageobj=findViewById(R.id.manage);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL CREATE USER","* MYSQL DROP USER","* MYSQL SHOW USERS","* CHANGE USER PASSWORD",""};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        manageobj.setAdapter(adapter);

        manageobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(position==0){
                    Intent obj=new Intent(ManagementActivity.this, CreUserActivity.class);
                    startActivity(obj);
                } else if (position==1) {
                    Intent obj=new Intent(ManagementActivity.this, DroUserActivity.class);
                    startActivity(obj);
                }else if (position==2) {
                    Intent obj=new Intent(ManagementActivity.this, ShoUserActivity.class);
                    startActivity(obj);
                }else if (position==3) {
                    Intent obj=new Intent(ManagementActivity.this, ChangeActivity.class);
                    startActivity(obj);
                }
            }
        });
        testobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(ManagementActivity.this,ManagetestActivity.class);
                startActivity(intent);
            }
        });
    }
}