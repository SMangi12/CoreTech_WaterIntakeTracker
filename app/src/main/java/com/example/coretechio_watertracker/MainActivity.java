package com.example.coretechio_watertracker;
import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
public class MainActivity extends AppCompatActivity {
    TextView tvWaterCount, tvDate;
    Button btnAddWater, btnReset;
    int waterCount = 0;
    SharedPreferences prefs;
    String currentDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvWaterCount = findViewById(R.id.tvWaterCount);
        tvDate = findViewById(R.id.tvDate);
        btnAddWater = findViewById(R.id.btnAddWater);
        btnReset = findViewById(R.id.btnReset);

        prefs = getSharedPreferences("WaterTrackerPrefs", MODE_PRIVATE);
        currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Calendar.getInstance().getTime());
        tvDate.setText("Date: " + currentDate);

        // Load saved data
        String savedDate = prefs.getString("date", "");
        if (savedDate.equals(currentDate)) {
            waterCount = prefs.getInt("waterCount", 0);
        } else {
            waterCount = 0; // Reset for new day
            saveData();
        }
        updateUI();

        btnAddWater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                waterCount++;
                saveData();
                updateUI();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                waterCount = 0;
                saveData();
                updateUI();
            }
        });
    }

    private void updateUI() {
        tvWaterCount.setText(waterCount + " Glasses");
    }

    private void saveData() {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt("waterCount", waterCount);
        editor.putString("date", currentDate);
        editor.apply();
    }
}
