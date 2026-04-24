package com.sveri.patrollingproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class ReportandRegister extends AppCompatActivity {
    Button report,register,show;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reportand_register);
        initialize();
        report.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1=new Intent(getApplicationContext(),Report.class);
                startActivity(i1);
            }
        });
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i2=new Intent(getApplicationContext(), UserRegister.class);
                startActivity(i2);
            }
        });
        show.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i3=new Intent(getApplicationContext(), ShowRegistered.class);
                startActivity(i3);
            }
        });
    }
    public void initialize(){
        report=findViewById(R.id.report);
        register=findViewById(R.id.register);
        show=findViewById(R.id.show);
    }
}