package com.example.unitconverter;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ArrayAdapter;   // <-- IMPORTANT

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText inputValue;
    Spinner fromUnit, toUnit;
    Button convertBtn;
    TextView resultText;

    String[] lengthUnits = {"Centimeter", "Meter", "Kilometer"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputValue = findViewById(R.id.inputValue);
        fromUnit = findViewById(R.id.fromUnit);
        toUnit = findViewById(R.id.toUnit);
        convertBtn = findViewById(R.id.convertBtn);
        resultText = findViewById(R.id.resultText);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                lengthUnits
        );

        fromUnit.setAdapter(adapter);
        toUnit.setAdapter(adapter);

        convertBtn.setOnClickListener(v -> convertValues());
    }

    private void convertValues() {
        double input = Double.parseDouble(inputValue.getText().toString());
        String from = fromUnit.getSelectedItem().toString();
        String to = toUnit.getSelectedItem().toString();
        double result = 0;

        if (from.equals("Centimeter")) input /= 100;
        else if (from.equals("Kilometer")) input *= 1000;

        if (to.equals("Centimeter")) result = input * 100;
        else if (to.equals("Meter")) result = input;
        else if (to.equals("Kilometer")) result = input / 1000;

        resultText.setText("Result: " + result);
    }
}
