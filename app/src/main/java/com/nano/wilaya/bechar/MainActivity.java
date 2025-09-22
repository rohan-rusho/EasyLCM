package com.nano.wilaya.bechar;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    AppCompatEditText inputNumber1, inputNumber2;
    AppCompatButton btnCalculate, btnShare, btnCopy;
    TextView textLCMResult, textResultPlaceholder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNumber1 = findViewById(R.id.inputNumber1);
        inputNumber2 = findViewById(R.id.inputNumber2);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);
        textLCMResult = findViewById(R.id.textLCMResult);
        textResultPlaceholder = findViewById(R.id.textResultPlaceholder);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateLCM();
            }
        });
    }

    private void calculateLCM() {
        String num1str = inputNumber1.getText().toString().trim();
        String num2str = inputNumber2.getText().toString().trim();

        if (TextUtils.isEmpty(num1str) || TextUtils.isEmpty(num2str)) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int num1 = Integer.parseInt(num1str);
            int num2 = Integer.parseInt(num2str);

            if (num1 <= 0 || num2 <= 0) {
                Toast.makeText(this, "Enter positive integers only", Toast.LENGTH_SHORT).show();
                return;
            }

            int lcm = lcm(num1, num2);
            textResultPlaceholder.setText("LCM of " + num1 + " and " + num2 + " is:");
            textLCMResult.setText(String.valueOf(lcm));

            btnShare.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Enter valid integers.", Toast.LENGTH_SHORT).show();
        }
    }

    // Utility to compute GCD
    private int gcd(int a, int b) {
        while (b != 0) {
            int tmp = b;
            b = a % b;
            a = tmp;
        }
        return a;
    }

    // Utility to compute LCM
    private int lcm(int a, int b) {
        return a * (b / gcd(a, b));
    }
}