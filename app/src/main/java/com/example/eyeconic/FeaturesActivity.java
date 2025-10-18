package com.example.eyeconic;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FeaturesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_features);

        Button btnEmergencyContacts = findViewById(R.id.btnEmergencyContacts);
        Button btnAlerts = findViewById(R.id.btnAlerts);
        Button btnTrackLocation = findViewById(R.id.btnTrackLocation);
        Button btnGestures = findViewById(R.id.btnGestures);

        // Open Emergency Contacts screen
        btnEmergencyContacts.setOnClickListener(v -> {
            Intent intent = new Intent(FeaturesActivity.this, EmergencyContactsActivity.class);
            startActivity(intent);
        });

        // Show placeholder messages for now
        btnAlerts.setOnClickListener(v ->
                Toast.makeText(this, "Alerts feature coming soon!", Toast.LENGTH_SHORT).show());

        btnTrackLocation.setOnClickListener(v ->
                Toast.makeText(this, "Location tracking coming soon!", Toast.LENGTH_SHORT).show());

        btnGestures.setOnClickListener(v ->
                Toast.makeText(this, "Gesture configuration coming soon!", Toast.LENGTH_SHORT).show());
    }
}
