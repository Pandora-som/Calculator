package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    TextView num_1, num_2, sign_var, answer_var;
    Button plus_sign, minus_sign, more_sign, cut_sign, delete_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        num_1 = findViewById(R.id.num_1);
        num_2 = findViewById(R.id.num_2);
        sign_var = findViewById(R.id.sign_var);
        answer_var = findViewById(R.id.answer_var);

        plus_sign = findViewById(R.id.plus_sign);
        minus_sign = findViewById(R.id.minus_sign);
        more_sign = findViewById(R.id.more_sign);
        cut_sign = findViewById(R.id.cut_sign);
        delete_btn = findViewById(R.id.delete_btn);

        plus_sign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sign_var.setText("+");
                double num1 = !num_1.getText().toString().isEmpty() ? Double.parseDouble(num_1.getText().toString()) : 0;
                double num2 = !num_2.getText().toString().isEmpty() ? Double.parseDouble(num_2.getText().toString()) : 0;
                double res = num1 + num2;
                String plus_res = Double.toString(res);
                answer_var.setText(plus_res);
            }
        });
        minus_sign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sign_var.setText("-");
                double num1 = !num_1.getText().toString().isEmpty() ? Double.parseDouble(num_1.getText().toString()) : 0;
                double num2 = !num_2.getText().toString().isEmpty() ? Double.parseDouble(num_2.getText().toString()) : 0;
                double res = num1 - num2;
                String minus_res = Double.toString(res);
                answer_var.setText(minus_res);
            }
        });
        more_sign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sign_var.setText("x");
                double num1 = !num_1.getText().toString().isEmpty() ? Double.parseDouble(num_1.getText().toString()) : 0;
                double num2 = !num_2.getText().toString().isEmpty() ? Double.parseDouble(num_2.getText().toString()) : 0;
                double res = num1 * num2;
                String more_res = Double.toString(Math.round(res * 10000.0) / 10000.0);
                answer_var.setText(more_res);
            }
        });
        cut_sign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sign_var.setText("/");
                double num1 = !num_1.getText().toString().isEmpty() ? Double.parseDouble(num_1.getText().toString()) : 0;
                double num2 = !num_2.getText().toString().isEmpty() ? Double.parseDouble(num_2.getText().toString()) : 0;
                if (num2 != 0) {
                    double res = num1 / num2;
                    String cut_res = Double.toString(Math.round(res * 10000.0) / 10000.0);
                    answer_var.setText(cut_res);
                } else {
                    answer_var.setText("Делить на 0 нельзя");
                }
            }
        });
        delete_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num_1.setText("");
                num_2.setText("");
                answer_var.setText("");
            }
        });
    }
}