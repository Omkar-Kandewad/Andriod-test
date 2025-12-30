package com.om.god;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ManagetestActivity extends AppCompatActivity implements View.OnClickListener {

    TextView totalQuestionsTextview;
    TextView questionTextview;
    Button ansA,ansB,ansC,ansD,submitbtn;
    int score=0;
    int totalQuestion=Manage1.question.length;
    int currentQuestionIndex=0;
    String selectedAnswer="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_managetest);

        totalQuestionsTextview=findViewById(R.id.total_question);
        questionTextview=findViewById(R.id.question);
        ansA=findViewById(R.id.ans_A);
        ansB=findViewById(R.id.ans_B);
        ansC=findViewById(R.id.ans_C);
        ansD=findViewById(R.id.ans_D);
        submitbtn=findViewById(R.id.submit_btn);

        ansA.setOnClickListener(this);
        ansB.setOnClickListener(this);
        ansC.setOnClickListener(this);
        ansD.setOnClickListener(this);
        submitbtn.setOnClickListener(this);

        totalQuestionsTextview.setText("Total Questions :"+totalQuestion);
        loadNewQuestion();
    }
    public void onClick(View v) {

        ansA.setBackgroundColor(Color.WHITE);
        ansB.setBackgroundColor(Color.WHITE);
        ansC.setBackgroundColor(Color.WHITE);
        ansD.setBackgroundColor(Color.WHITE);


        Button clickButton=(Button) v;
        if(clickButton.getId()==R.id.submit_btn){
            if(selectedAnswer.equals(Manage1.correctAnswers[currentQuestionIndex])){
                score++;
            }
            currentQuestionIndex++;
            loadNewQuestion();
        }else {
            selectedAnswer=clickButton.getText().toString();
            clickButton.setBackgroundColor(Color.MAGENTA);
        }
    }
    void loadNewQuestion(){

        if(currentQuestionIndex==totalQuestion){
            finishquiz();
            return;
        }
        questionTextview.setText(Manage1.question[currentQuestionIndex]);
        ansA.setText(Manage1.choices[currentQuestionIndex][0]);
        ansB.setText(Manage1.choices[currentQuestionIndex][1]);
        ansC.setText(Manage1.choices[currentQuestionIndex][2]);
        ansD.setText(Manage1.choices[currentQuestionIndex][3]);

    }
    void finishquiz(){
        String passStatus="";
        if(score>totalQuestion*0.60){
            passStatus="passed";
        }
        else {
            passStatus="failed";
        }
        new AlertDialog.Builder(this)
                .setTitle(passStatus)
                .setMessage("Score is "+score+" out of "+totalQuestion)
                .setPositiveButton("Restart",((dialog, which) -> restartquiz()))
                .setCancelable(false)
                .show();
    }
    void restartquiz(){
        score=0;
        currentQuestionIndex=0;
        loadNewQuestion();
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
    public void onBackPressed() {
        AlertDialog.Builder obj = new AlertDialog.Builder(this);
        obj.setIcon(R.drawable.om).
                setMessage("Do you want to exit ?").
                setCancelable(false).
                setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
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