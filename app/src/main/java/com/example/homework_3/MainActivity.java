package com.example.homework_3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
public class MainActivity extends AppCompatActivity {

    private TextView tvResult;
    private String current = "";
    private String operator = "";
    private double firstOperand = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvResult = findViewById(R.id.tvResult);

        View.OnClickListener numberClick;
        numberClick = v -> {
            Button b = (Button) v;
            current += b.getText().toString();
            tvResult.setText(current);
        };

        int[] numberIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };
        for (int id : numberIds) {
            findViewById(id).setOnClickListener(numberClick);
        }

        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (!current.contains(".")) {
                current += ".";
                tvResult.setText(current);
            }
        });

        findViewById(R.id.btnClear).setOnClickListener(v -> {
            current = "";
            operator = "";
            firstOperand = 0;
            tvResult.setText("0");
        });

        findViewById(R.id.btnMinus).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> setOperator("/"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> setOperator("*"));

        findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());
    }

    private void setOperator(String op) {
        if (!current.isEmpty()) {
            firstOperand = Double.parseDouble(current);
            operator = op;
            current = "";
        }
    }

    private void calculate() {
        if (!current.isEmpty() && !operator.isEmpty()) {
            double secondOperand = Double.parseDouble(current);
            double result = 0;
            switch (operator) {
                case "-": result = firstOperand - secondOperand; break;
                case "*": result = firstOperand * secondOperand; break;
                case "/":
                    if (secondOperand != 0) result = firstOperand / secondOperand;
                    else {
                        tvResult.setText("Ошибка");
                        return;
                    }
                    break;
            }
            current = String.valueOf(result);
            if (current.endsWith(".0")) current = current.replace(".0", "");
            tvResult.setText(current);
            operator = "";
        }
    }
}