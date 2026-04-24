package com.sveri.patrollingproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Report extends AppCompatActivity {
    private static final String TAG = "ReportActivity";

    private RecyclerView recyclerView;
    private ReportViewAdapter reportViewAdapter;
    private DatabaseReference root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        // Initialize Firebase Database reference
        FirebaseDatabase fdb = FirebaseDatabase.getInstance();
        root = fdb.getReference().child("Regular_Data");

        // Initialize RecyclerView and its adapter
        recyclerView = findViewById(R.id.recView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        reportViewAdapter = new ReportViewAdapter(this, new ArrayList<Model>());
        recyclerView.setAdapter(reportViewAdapter);

        // Fetch data from Firebase
        fetchDataFromFirebase();
    }

    private void fetchDataFromFirebase() {
        root.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                ArrayList<Model> list = new ArrayList<>();
                for(DataSnapshot dataSnapshot: snapshot.getChildren()){
                    if(dataSnapshot.exists()){
                        String bakkal = dataSnapshot.child("Bakkal No").getValue(String.class);
                        String post = dataSnapshot.child("Post").getValue(String.class);
                        String regAct = dataSnapshot.child("Regular Activity").getValue(String.class);
                        String spAct = dataSnapshot.child("Special Activity").getValue(String.class);
                        String location = dataSnapshot.child("Location").getValue(String.class);
                        String date = dataSnapshot.child("Date").getValue(String.class);
                        String time = dataSnapshot.child("Time").getValue(String.class);
                        String photo=dataSnapshot.child("photo").getValue(String.class);
                        Model obj = new Model(bakkal, post, regAct, spAct, location, date, time,photo);
                        list.add(obj);
                    }
                }
                reportViewAdapter.setData(list);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e(TAG, "Failed to read value.", error.toException());
            }
        });
    }
}
