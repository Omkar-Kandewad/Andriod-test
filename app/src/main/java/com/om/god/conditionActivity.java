package com.om.god;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

public class conditionActivity extends AppCompatActivity {

    ListView condobj;
    Button testobj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_condition);

        condobj=findViewById(R.id.cond);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL OR","* MYSQL AND","* MYSQL AND OR","* MYSQL BOOLEAN","* MYSQL LIKE","* MYSQL IN","* MYSQL ANY",
        "* MYSQL EXISTS","* MYSQL NOT","* MYSQL NOT EUAL","* MYSQL IS NULL","* MYSQL IS NOT NULL","* MYSQL BETWEEN"};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        condobj.setAdapter(adapter);

        condobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (position==0){
                    Intent obj=new Intent(conditionActivity.this, OrActivity.class);
                    startActivity(obj);
                } else if (position==1) {
                    Intent obj=new Intent(conditionActivity.this, AndActivity.class);
                    startActivity(obj);
                }else if (position==2) {
                    Intent obj=new Intent(conditionActivity.this, AndOrActivity.class);
                    startActivity(obj);
                }else if (position==3) {
                    Intent obj=new Intent(conditionActivity.this, BooleanActivity.class);
                    startActivity(obj);
                }else if (position==4) {
                    Intent obj=new Intent(conditionActivity.this, LikeActivity.class);
                    startActivity(obj);
                }else if (position==5) {
                    Intent obj=new Intent(conditionActivity.this, InActivity.class);
                    startActivity(obj);
                }else if (position==6) {
                    Intent obj=new Intent(conditionActivity.this, AnyActivity.class);
                    startActivity(obj);
                }else if (position==7) {
                    Intent obj=new Intent(conditionActivity.this, ExistsActivity.class);
                    startActivity(obj);
                }else if (position==8) {
                    Intent obj=new Intent(conditionActivity.this, NotActivity.class);
                    startActivity(obj);
                }else if (position==9) {
                    Intent obj=new Intent(conditionActivity.this, NotEqualActivity.class);
                    startActivity(obj);
                }else if (position==10) {
                    Intent obj=new Intent(conditionActivity.this, IsNullActivity.class);
                    startActivity(obj);
                }else if (position==11) {
                    Intent obj=new Intent(conditionActivity.this, IsNotNullActivity.class);
                    startActivity(obj);
                }else if (position==12) {
                    Intent obj=new Intent(conditionActivity.this, BetweenActivity.class);
                    startActivity(obj);
                }
            }
        });
        testobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(conditionActivity.this, condtestActivity.class);
                startActivity(intent);
            }
        });
    }
}