package com.example.zonktacticsalfa1;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class SevenActivity extends MasterActivity implements SensorEventListener {
    private final String TV_STR = "ערכי הניעור: \n";
    private TextView tvInfoSensor;
    private Button btnSensor;
    private SensorManager sensorManager;
    private Sensor accelerometer;
    private boolean isListening = false;
    private double maxAccel = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seven);

        tvInfoSensor = findViewById(R.id.tvInfoSensor);
        btnSensor = findViewById(R.id.button5);

        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        if (sensorManager != null) {
            accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        }
    }

    public void startListenSensor(View view) {
        if (accelerometer == null) {
            Toast.makeText(this, "חיישן התאוצה אינו נתמך במכשיר זה", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isListening) {
            startSensor();
        } else {
            stopSensor();
        }
    }

    private void startSensor() {
        if (sensorManager != null && accelerometer != null) {
            maxAccel = 0.0;
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
            isListening = true;
            btnSensor.setText("עצור האזנה לניעור הטלפון");
            Toast.makeText(this, "האזנה לחיישן הופעלה", Toast.LENGTH_SHORT).show();
        }
    }

    private void stopSensor() {
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
            isListening = false;
            btnSensor.setText("הפעל האזנה לניעור הטלפון");
            Toast.makeText(this, "האזנה לחיישן הופסקה", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            double currentAccel = Math.abs(Math.sqrt(x * x + y * y + z * z) - SensorManager.GRAVITY_EARTH);
            if (currentAccel > maxAccel) {
                maxAccel = currentAccel;
            }

            String text = TV_STR + String.format(Locale.getDefault(),
                    "%.3f\nעוצמה מקסימלית: %.3f",
                    currentAccel, maxAccel);

            tvInfoSensor.setText(text);
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isListening) {
            stopSensor();
        }
    }
}
