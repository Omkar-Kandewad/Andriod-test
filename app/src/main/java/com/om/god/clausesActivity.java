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

public class clausesActivity extends AppCompatActivity {

    ListView clauseobj;
    Button testobj;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clauses);

        clauseobj=findViewById(R.id.clause);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL WHERE","* MYSQL DISTINCT","* MYSQL FROM","* MYSQL ORDER BY","* MYSQL GROUP BY","* MYSQL HAVING",""};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        clauseobj.setAdapter(adapter);

        clauseobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(position==0){
                    Intent obj=new Intent(clausesActivity.this, WhereActivity.class);
                    startActivity(obj);
                } else if (position==1) {
                    Intent obj=new Intent(clausesActivity.this, DistinctActivity.class);
                    startActivity(obj);
                } else if (position==2) {
                    Intent obj=new Intent(clausesActivity.this, FromActivity.class);
                    startActivity(obj);
                } else if (position==3) {
                    Intent obj=new Intent(clausesActivity.this, OrderByActivity.class);
                    startActivity(obj);
                } else if (position==4) {
                    Intent obj=new Intent(clausesActivity.this, GroupByActivity.class);
                    startActivity(obj);
                } else if (position==5) {
                    Intent obj=new Intent(clausesActivity.this,HavingActivity.class);
                    startActivity(obj);
                }
            }
        });
        testobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(clausesActivity.this,clausetestActivity.class);
                startActivity(intent);
            }
        });
    }
}