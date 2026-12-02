
package com.example.privacyguard.activities;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    EditText urlInput;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        urlInput = findViewById(R.id.urlInput);
        result = findViewById(R.id.result);
        Button checkBtn = findViewById(R.id.checkBtn);

        checkBtn.setOnClickListener(v -> {
            String url = urlInput.getText().toString();
            if(url.contains("http") && url.length() > 30){
                result.setText("⚠ Phishing Risk Detected");
            } else {
                result.setText("✅ Safe URL");
            }
        });
    }
}
