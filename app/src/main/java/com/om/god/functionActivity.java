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

public class functionActivity extends AppCompatActivity {

    ListView functionobj;
    Button mockobj;


    @SuppressLint({"MissingInflatedId", "WrongViewCast"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_function);

        functionobj=findViewById(R.id.function);
        mockobj=findViewById(R.id.mock);


        String name[]={"* MYSQL AGGREGATE FUNCTION","* MYSQL COUNT()","* MYSQL SUM()","* MYSQL AVG()","* MYSQL MIN()",
        "* MYSQL MAX()","* MYSQL GROUP_CONCAT()","* MYSQL FIRST()","* MYSQL LAST()",""};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        functionobj.setAdapter(adapter);

        functionobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(position==0){
                    Intent obj=new Intent(functionActivity.this, AggreFunActivity.class);
                    startActivity(obj);
                } else if (position==1) {
                    Intent obj=new Intent(functionActivity.this,CountActivity.class);
                    startActivity(obj);
                } else if (position==2) {
                    Intent obj=new Intent(functionActivity.this, SumActivity.class);
                    startActivity(obj);
                } else if (position==3) {
                    Intent obj=new Intent(functionActivity.this, AvgActivity.class);
                    startActivity(obj);
                } else if (position==4) {
                    Intent obj=new Intent(functionActivity.this, MinActivity.class);
                    startActivity(obj);
                } else if (position==5) {
                    Intent obj=new Intent(functionActivity.this, MaxActivity.class);
                    startActivity(obj);
                } else if (position==6) {
                    Intent obj=new Intent(functionActivity.this, GrouConActivity.class);
                    startActivity(obj);
                } else if (position==7) {
                    Intent obj=new Intent(functionActivity.this, FirstActivity.class);
                    startActivity(obj);
                } else if (position==8) {
                    Intent obj=new Intent(functionActivity.this, LastActivity.class);
                    startActivity(obj);
                }
            }
        });
        mockobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(functionActivity.this, MainActivity2.class);
                startActivity(intent);
            }
        });

    }
}