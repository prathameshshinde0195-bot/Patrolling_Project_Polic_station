package com.sveri.patrollingproject;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class QrScan extends AppCompatActivity {

    private static final int REQUEST_CAMERA_PERMISSION = 101;
    private static final int REQUEST_IMAGE_CAPTURE = 102;

    private EditText bno, post, ract, sact;
    private Button scanButton, uploadPhotoButton, submitButton;
    private ImageView imageView;

    private FusedLocationProviderClient fusedLocationClient;
    private LocationCallback locationCallback;
    private LocationRequest locationRequest;
    private Calendar calendar;
    private Geocoder geocoder;
    private String img;

    private FirebaseDatabase fdb = FirebaseDatabase.getInstance();
    private DatabaseReference root = fdb.getReference().child("Regular_Data");
    private String bkno, designation, regAct, spAct, lat, lang, date, time;
    Bitmap imageBitmap;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qr_scan);

        // Initialize views
        initialize();
        geocoder=new Geocoder(this,Locale.getDefault());
        locationRequest = LocationRequest.create();
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        locationRequest.setInterval(10000);

        // Initialize FusedLocationProviderClient
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        // Set up location callback
        locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(LocationResult locationResult) {
                if (locationResult == null) {
                    return;
                }
                for (Location location : locationResult.getLocations()) {
                    lat = String.valueOf(location.getLatitude());
                    lang = String.valueOf(location.getLongitude());
                }
            }
        };

        // Initialize calendar
        calendar = Calendar.getInstance();

        // Set click listener for submit button
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get input values
                bkno = bno.getText().toString().trim();
                designation = post.getText().toString().trim();
                regAct = ract.getText().toString().trim();
                spAct = sact.getText().toString().trim();

                // Get current date and time
                date = calendar.get(Calendar.DAY_OF_MONTH) + "/" +
                        (calendar.get(Calendar.MONTH) + 1) + "/" +
                        calendar.get(Calendar.YEAR);
                time = calendar.get(Calendar.HOUR_OF_DAY) + ":" +
                        calendar.get(Calendar.MINUTE) + ":" +
                        calendar.get(Calendar.SECOND);

                // Check if any field is empty
                if (bkno.isEmpty() || designation.isEmpty() || regAct.isEmpty()) {
                    Toast.makeText(QrScan.this, "Some fields are empty", Toast.LENGTH_SHORT).show();
                } else {
                    // Push data to Firebase Database
                    String location = getLocationName(lat, lang);
                    HashMap<String, String> map = new HashMap<>();
                    map.put("Bakkal No", bkno);
                    map.put("Post", designation);
                    map.put("Regular Activity", regAct);
                    map.put("Special Activity", spAct);
                    map.put("Location", location);
                    map.put("Date", date);
                    map.put("Time", time);
                    map.put("Photo", img); // Include the Base64 encoded image string
                    root.push().setValue(map).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            Toast.makeText(QrScan.this, "Data Added", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });

        // Set click listener for scan button
        scanButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent inte = new Intent(QrScan.this, ScanMain.class);
                startActivity(inte);
            }
        });

        // Set click listener for upload photo button
        uploadPhotoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Check camera permission and open camera
                checkCameraPermissionAndOpenCamera();
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        startLocationUpdates();
    }

    @Override
    protected void onStop() {
        super.onStop();
        stopLocationUpdates();
    }

    private void startLocationUpdates() {
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        fusedLocationClient.requestLocationUpdates(locationRequest, locationCallback, null);
    }

    private void stopLocationUpdates() {
        fusedLocationClient.removeLocationUpdates(locationCallback);
    }

    private void initialize() {
        bno = findViewById(R.id.bno);
        post = findViewById(R.id.post);
        ract = findViewById(R.id.ract);
        sact = findViewById(R.id.sact);
        scanButton = findViewById(R.id.scan);
        uploadPhotoButton = findViewById(R.id.photo);
        submitButton = findViewById(R.id.submit);
        imageView = findViewById(R.id.image);
    }

    private void checkCameraPermissionAndOpenCamera() {
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
        } else {
            openCamera();
        }
    }

    private void openCamera() {
        // Add code to open camera
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission granted, open the camera
                openCamera();
            } else {
                Toast.makeText(this, "Camera permission is required to capture photos.", Toast.LENGTH_SHORT).show();
            }
        }
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK) {
            Bundle extras = data.getExtras();
            imageBitmap = (Bitmap) extras.get("data");
            // Set the captured image to the ImageView
            imageView.setImageBitmap(imageBitmap);
            // Make the ImageView visible
            imageView.setVisibility(View.VISIBLE);

            // Convert the Bitmap to Base64 string
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
            byte[] imageData = baos.toByteArray();
            img = Base64.getEncoder().encodeToString(imageData);
        }
    }


    private String getLocationName(String lat,String lang){
        double latitude=Double.parseDouble(lat);
        double longitude=Double.parseDouble(lang);
        try{
            List<Address> addresses=geocoder.getFromLocation(latitude,longitude,1);
            if((addresses!=null)&&!addresses.isEmpty()){
                Address address=addresses.get(0);
                StringBuilder locationName=new StringBuilder();
                for (int i=0;i<=address.getMaxAddressLineIndex();i++){
                    locationName.append(address.getAddressLine(i));
                    if(i<address.getMaxAddressLineIndex()){
                        locationName.append(",");
                    }
                }
                return locationName.toString();
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
        return "Locationn not found";
    }
}