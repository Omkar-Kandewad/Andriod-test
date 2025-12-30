package com.om.god;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

public class triggerActivity extends AppCompatActivity {

    ListView triggerobj;
    Button testobj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trigger);

        triggerobj=findViewById(R.id.trigger);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL TRIGGER","* MYSQL CREATE TRIGGER","* MYSQL SHOW TRIGGER","* MYSQL DROP TRIGGER",
        "* BEFORE INSERT TRIGGER","* AFTER INSERT TRIGGER","* MYSQL BEFORE UPDATE TRIGGER","* MYSQL AFTER UPDATE TRIGGER",
        "* MYSQL BEFORE DELETE TRIGGER","* MYSQL AFTER DELETE TRIGGER",""};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        triggerobj.setAdapter(adapter);
        
        triggerobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(position==0){
                    Intent obj=new Intent(triggerActivity.this,TriActivity.class);
                    startActivity(obj);
                } else if (position==1) {
                   Intent obj=new Intent(triggerActivity.this, TriCreActivity.class);
                   startActivity(obj);
                }else if (position==2) {
                    Intent obj=new Intent(triggerActivity.this, TrishoActivity.class);
                    startActivity(obj);
                }else if (position==3) {
                    Intent obj=new Intent(triggerActivity.this, TriDroActivity.class);
                    startActivity(obj);
                }else if (position==4) {
                    Intent obj=new Intent(triggerActivity.this, TriBefInsActivity.class);
                    startActivity(obj);
                }else if (position==5) {
                    Intent obj=new Intent(triggerActivity.this, TriAftInsActivity.class);
                    startActivity(obj);
                }else if (position==6) {
                    Intent obj=new Intent(triggerActivity.this, TriBefUpdActivity.class);
                    startActivity(obj);
                }else if (position==7) {
                    Intent obj=new Intent(triggerActivity.this, TriAftUpdActivity.class);
                    startActivity(obj);
                }else if (position==8) {
                    Intent obj=new Intent(triggerActivity.this, TriBefDelActivity.class);
                    startActivity(obj);
                }else if (position==9) {
                    Intent obj=new Intent(triggerActivity.this, TriAftDelActivity.class);
                    startActivity(obj);
                }
            }
        });
        testobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(triggerActivity.this, trigertestActivity.class);
                startActivity(intent);
            }
        });
    }
}