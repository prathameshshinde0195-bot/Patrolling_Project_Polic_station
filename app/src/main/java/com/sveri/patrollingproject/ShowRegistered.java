package com.sveri.patrollingproject;

import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ShowRegistered extends AppCompatActivity {
    private RecyclerView recyclerView;
private FirebaseDatabase fdb=FirebaseDatabase.getInstance();
private RegisterViewAdapter registerViewAdapter;
private final DatabaseReference root=fdb.getReference().child("Registered_Data");
private ArrayList<RegisterModel> list;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show_registered);

    }
}
