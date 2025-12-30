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



public class joinActivity extends AppCompatActivity {

    ListView joinobj;
    Button testobj;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_join);

        joinobj=findViewById(R.id.join);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL INNER JOIN","* MYSQL LEFT JOIN","* MYSQL RIGHT JOIN","* MYSQL CROSS JOIN",
                "* MYSQL SELF JOIN","* MYSQL DELETE JOIN","* MYSQL EQUIJOIN","* MYSQL NATURAL JOIN",""};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        joinobj.setAdapter(adapter);

        joinobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(position==0){
                    Intent obj=new Intent(joinActivity.this,InnerJoinActivity.class);
                    startActivity(obj);
                } else if (position==1) {
                    Intent obj=new Intent(joinActivity.this, LeftJoinActivity.class);
                    startActivity(obj);
                }else if (position==2) {
                    Intent obj=new Intent(joinActivity.this, RightJoinActivity.class);
                    startActivity(obj);
                }else if (position==3) {
                    Intent obj=new Intent(joinActivity.this,CrossJoinActivity.class );
                    startActivity(obj);
                }else if (position==4) {
                    Intent obj=new Intent(joinActivity.this,SelfJoinActivity.class );
                    startActivity(obj);
                }else if (position==5) {
                    Intent obj=new Intent(joinActivity.this, DeleteJoinActivity.class);
                    startActivity(obj);
                }else if (position==6) {
                    Intent obj=new Intent(joinActivity.this,MysqlEquijoinActivity.class );
                    startActivity(obj);
                }else if (position==7) {
                    Intent obj=new Intent(joinActivity.this,NaturalJoinActivity.class );
                    startActivity(obj);
                }else if (position==8) {
                    Intent obj=new Intent(joinActivity.this, LeftRightActivity.class);
                    startActivity(obj);
                }
            }
        });
        testobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(joinActivity.this, jointestActivity.class);
                startActivity(intent);
            }
        });
    }
}