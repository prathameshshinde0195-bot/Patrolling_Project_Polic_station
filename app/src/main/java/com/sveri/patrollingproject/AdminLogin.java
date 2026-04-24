package com.sveri.patrollingproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AdminLogin extends AppCompatActivity {
    EditText adminid,adminpass;
    private String admid,admpass;
    private static final String PREDEFINED_ID = "root123";
    private static final String PREDEFINED_PASSWORD = "zxc123";
    Button sub;
    SQLiteDatabase db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        initialize();

        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {String inputID = adminid.getText().toString();
                String inputPassword = adminpass.getText().toString();
                // Compare the input ID and password with the predefined ones
                if (inputID.equals(PREDEFINED_ID) && inputPassword.equals(PREDEFINED_PASSWORD)) {
                    //moving to Register and report activity
                    Intent i=new Intent(getApplicationContext(),ReportandRegister.class);
                    startActivity(i);
                    // ID and password match the predefined values
                    Toast.makeText(AdminLogin.this, "Login successful!", Toast.LENGTH_SHORT).show();
                } else {
                    // ID or password do not match the predefined values
                    Toast.makeText(AdminLogin.this, "Invalid ID or password!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    public void initialize()
    {
        adminid=findViewById(R.id.id);
        adminpass=findViewById(R.id.pass);
        sub=findViewById(R.id.submit);
    }
}