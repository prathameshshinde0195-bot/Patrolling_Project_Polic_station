package com.sveri.patrollingproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    Button login,cologin,scan;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initialize();

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent adminLogin=new Intent(getApplicationContext(),AdminLogin.class);
                startActivity(adminLogin);
            }
        });
        /*cologin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent reg=new Intent(getApplicationContext(), Register.class);
                startActivity(reg);
            }
        });*/
        scan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sc=new Intent(getApplicationContext(),QrScan.class);
                startActivity(sc);
            }
        });
    }
    public void initialize()
    {
        login=findViewById(R.id.login);
        cologin=findViewById(R.id.cologin);
        scan=findViewById(R.id.qrscan);
    }
}