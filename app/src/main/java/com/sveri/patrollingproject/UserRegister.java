package com.sveri.patrollingproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class UserRegister extends AppCompatActivity {
    EditText bkNo,name,ph,post,addr;
    Button sub;
    private FirebaseDatabase fdb = FirebaseDatabase.getInstance();
    private DatabaseReference root = fdb.getReference().child("Registered_Data");

    private String bakkalNo,uname,ppost,address,phone;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_register);
        inotialize();
        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bakkalNo=bkNo.getText().toString().trim();
                uname=name.getText().toString().trim();
                ppost=post.getText().toString().trim();
                address=addr.getText().toString().trim();
                phone=ph.getText().toString().trim();

                if(bakkalNo.isEmpty()||uname.isEmpty()||ppost.isEmpty()||address.isEmpty()||phone.isEmpty())
                {
                    Toast.makeText(UserRegister.this, "Some fields are empty", Toast.LENGTH_SHORT).show();
                }
                else {
                    HashMap<String,String>map=new HashMap<>();
                    map.put("Bakkal No",bakkalNo);
                    map.put("Name",uname);
                    map.put("Post",ppost);
                    map.put("Address",address);
                        map.put("Phone No",phone);
                    root.push().setValue(map).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            Toast.makeText(UserRegister.this, "Data Added", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });
    }
    public void inotialize()
    {
        bkNo=findViewById(R.id.bkno);
        name=findViewById(R.id.uname);
        post=findViewById(R.id.post);
        ph=findViewById(R.id.uphno);
        sub=findViewById(R.id.submit);
        addr=findViewById(R.id.addr);
    }
}