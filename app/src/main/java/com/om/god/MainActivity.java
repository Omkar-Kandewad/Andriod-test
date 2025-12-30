package com.om.god;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    ImageView img;
    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

      img=findViewById(R.id.img);
      img.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              Intent obj=new Intent(MainActivity.this,secondActivity.class);
             startActivity(obj);
          }
      });

    }
    public void onBackPressed() {
        AlertDialog.Builder obj = new AlertDialog.Builder(this);
        obj.setIcon(R.drawable.om).
                setMessage("Do you want to exit ?").
                setCancelable(false).
                setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which){
                        finishAffinity();
                    }
                }).
                setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
        AlertDialog a = obj.create();
        a.setTitle("MYSQL");
        a.show();
    }
}