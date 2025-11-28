package com.flowerbrighten.bestfloower212;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextSalary;
    private AppCompatButton btnCalcSplit, btnCopy, btnShare, btnReset;
    private CardView resultCardSalarySplitX;
    private TextView textSalarySplitResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextSalary = findViewById(R.id.editTextSalary);
        btnCalcSplit = findViewById(R.id.btnCalcSplit);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCardSalarySplitX = findViewById(R.id.resultCardSalarySplitX);
        textSalarySplitResult = findViewById(R.id.textSalarySplitResult);

        resultCardSalarySplitX.setVisibility(View.VISIBLE);
        textSalarySplitResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalcSplit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSplit();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateSplit() {
        String salaryStr = editTextSalary.getText().toString().trim();

        if (salaryStr.isEmpty()) {
            Toast.makeText(this, "Please enter your monthly salary.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double monthly = Double.parseDouble(salaryStr);

            if (monthly <= 0) {
                Toast.makeText(this, "Please enter a positive salary.", Toast.LENGTH_SHORT).show();
                return;
            }

            double daily = monthly / 30.0;
            double hourly = daily / 8.0;

            resultText = "Daily Salary: " + format.format(daily) +
                    "\nHourly Salary: " + format.format(hourly);
            textSalarySplitResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);

            editTextSalary.setText("");
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid number.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SalarySplitX Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextSalary.setText("");
        resultText = "";
        textSalarySplitResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}