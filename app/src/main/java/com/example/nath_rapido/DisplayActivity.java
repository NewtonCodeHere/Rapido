package com.example.nath_rapido;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DisplayActivity extends AppCompatActivity {

    TextView detailsText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        detailsText = findViewById(R.id.detailsText);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String name = extras.getString("name");
            String email = extras.getString("email");
            String gender = extras.getString("gender");
            String phone = extras.getString("phone"); // was 'mobile'
            String dob = extras.getString("dob");
            String city = extras.getString("city");
            String vehicle = extras.getString("vehicle"); // was 'rideType'
            String emergency = extras.getString("emergency");
            String password = extras.getString("password");

            String displayText = "Registration Details:\n\n"
                    + "Name: " + name + "\n"
                    + "Email: " + email + "\n"
                    + "Password: "+ password+"\n"
                    + "Gender: " + gender + "\n"
                    + "Phone: " + phone + "\n"
                    + "Date of Birth: " + dob + "\n"
                    + "City: " + city + "\n"
                    + "Preferred Vehicle: " + vehicle + "\n"
                    + "Emergency Contact: " + emergency;

            detailsText.setText(displayText);
        }
    }
}
