package com.sveri.patrollingproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

public class QRScannerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qrscanner);
        new IntentIntegrator(this).initiateScan();
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        if (result != null) {
            if (result.getContents() != null) {
                // Process the scanned QR code content
                String scannedContent = result.getContents();
                // Here you would parse the scanned content to extract location data
                // Then, save the location data to Firebase
                saveLocationToFirebase(scannedContent);
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    private void saveLocationToFirebase(String locationData) {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference locationsRef = database.getReference("Regular_Data");
        String key = locationsRef.push().getKey();
        locationsRef.child(key).setValue(locationData);
    }
}