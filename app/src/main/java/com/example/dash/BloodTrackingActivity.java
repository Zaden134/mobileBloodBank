package com.example.dash;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BloodTrackingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blood_tracking);

        TextView txt = findViewById(R.id.txtTracking);
        txt.setText("Theo dõi các yêu cầu máu đang được xử lý...");
    }
}
