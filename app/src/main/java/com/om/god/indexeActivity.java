package com.om.god;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

public class indexeActivity extends AppCompatActivity {

    ListView listiobj;
    Button testobj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_indexe);

        listiobj=findViewById(R.id.listi);
        testobj=findViewById(R.id.test);

        String name[]={"* MYSQL CREATE INDEX","* MYSQL DROP INDEX","* MYSQL SHOW INDEXES","* MYSQL UNIQUE INDEX",
        "* MYSQL CLUSTERED","* MYSQL NON-CLUSTERED",""};

        ArrayAdapter<String> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,name);
        listiobj.setAdapter(adapter);

        listiobj.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(position==0){
                    Intent obj=new Intent(indexeActivity.this, indCreActivity.class);
                    startActivity(obj);
                } else if (position==1) {
                    Intent obj=new Intent(indexeActivity.this,indDroActivity.class);
                    startActivity(obj);
                } else if (position==2) {
                    Intent obj=new Intent(indexeActivity.this, indShoActivity.class);
                    startActivity(obj);
                }else if (position==3) {
                    Intent obj=new Intent(indexeActivity.this, indUniActivity.class);
                    startActivity(obj);
                }else if (position==4) {
                    Intent obj=new Intent(indexeActivity.this, clusActivity.class);
                    startActivity(obj);
                }else if (position==5) {
                    Intent obj=new Intent(indexeActivity.this, clusornonActivity.class);
                    startActivity(obj);
                }
            }
        });
        testobj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(indexeActivity.this,indextesActivity.class);
                startActivity(intent);
            }
        });
    }
}