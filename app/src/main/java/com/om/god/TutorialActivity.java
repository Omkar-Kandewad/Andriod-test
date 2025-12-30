package com.om.god;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

public class TutorialActivity extends AppCompatActivity {
     ListView list;
     Button testobj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tutorial);

        list=findViewById(R.id.list);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL TUTORIAL","* MYSQL FEATURES","* MYSQL VERSIONS","* MYSQL DATA TYPES","* MYSQL VARIABLES","* MYSQL INSTALLATION",""};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        list.setAdapter(adapter);

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(position==0){
                    Intent obj=new Intent(TutorialActivity.this, Tutorial2Activity.class);
                    startActivity(obj);
                } else if (position==1) {
                    Intent obj=new Intent(TutorialActivity.this, featureActivity.class);
                    startActivity(obj);
                } else if (position==2) {
                    Intent obj=new Intent(TutorialActivity.this, versionActivity.class);
                    startActivity(obj);
                } else if (position==3) {
                    Intent obj=new Intent(TutorialActivity.this, datatypeActivity.class);
                    startActivity(obj);
                } else if (position==4) {
                    Intent obj=new Intent(TutorialActivity.this, variableActivity.class);
                    startActivity(obj);
                } else if (position==5) {
                    Intent obj=new Intent(TutorialActivity.this,installActivity.class);
                    startActivity(obj);
                }
            }
        });
        testobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(TutorialActivity.this, TutorialtestActivity.class);
                startActivity(intent);
            }
        });
    }
}