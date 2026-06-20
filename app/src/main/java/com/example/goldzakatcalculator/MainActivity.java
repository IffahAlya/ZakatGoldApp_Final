package com.example.goldzakatcalculator;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etWeight, etValue;
    RadioGroup rgType;
    RadioButton rbKeep;
    Button btnCalculate;
    TextView tvTotalValue, tvWeightMinusX, tvPayableValue, tvTotalZakat;

    // URL GitHub rasmi awak
    private final String GITHUB_URL = "https://github.com/IffahAlya/ZakatGoldApp";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etWeight = findViewById(R.id.etWeight);
        etValue = findViewById(R.id.etValue);
        rgType = findViewById(R.id.rgType);
        rbKeep = findViewById(R.id.rbKeep);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvWeightMinusX = findViewById(R.id.tvWeightMinusX);
        tvPayableValue = findViewById(R.id.tvPayableValue);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateZakat();
            }
        });
    }

    private void calculateZakat() {
        String weightStr = etWeight.getText().toString().trim();
        String valueStr = etValue.getText().toString().trim();

        if (weightStr.isEmpty()) {
            etWeight.setError("Sila masukkan berat emas");
            return;
        }
        if (valueStr.isEmpty()) {
            etValue.setError("Sila masukkan nilai semasa emas");
            return;
        }

        double weight = Double.parseDouble(weightStr);
        double goldValue = Double.parseDouble(valueStr);

        double xValue = rbKeep.isChecked() ? 85.0 : 200.0;

        double totalValue = weight * goldValue;
        double weightMinusX = weight - xValue;

        double payableValue = 0.0;
        double totalZakat = 0.0;

        if (weightMinusX > 0) {
            payableValue = weightMinusX * goldValue;
            totalZakat = payableValue * 0.025;
        }

        tvTotalValue.setText(String.format("Jumlah Nilai Emas: RM %.2f", totalValue));
        tvWeightMinusX.setText(String.format("Berat Emas Minus X: %.2f gram", weightMinusX));
        tvPayableValue.setText(String.format("Nilai Emas Layak Zakat: RM %.2f", payableValue));
        tvTotalZakat.setText(String.format("Jumlah Zakat: RM %.2f", totalZakat));

        Toast.makeText(this, "Pengiraan berjaya dikemas kini", Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_share) {
            shareApplication();
            return true;
        } else if (id == R.id.action_about) {
            showAboutDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void shareApplication() {
        android.content.Intent shareIntent = new android.content.Intent(android.content.Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(android.content.Intent.EXTRA_SUBJECT, "ZakatGold App Source Code");
        shareIntent.putExtra(android.content.Intent.EXTRA_TEXT, "Check out my Zakat Gold Calculator application website: " + GITHUB_URL);

        startActivity(android.content.Intent.createChooser(shareIntent, "Share via"));
    }

    private void showAboutDialog() {
        String developerName = "NOR IFFAH ALYA BINTI MOKHTAR";
        String matrixNo = "2024788909";

        String message = "Developed by:\n" + developerName + " (" + matrixNo + ")\n\n" +
                "© 2026 All Rights Reserved\n\n" +
                "Application Website:\n" + GITHUB_URL;

        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("About ZakatGold App");
        builder.setMessage(message);
        builder.setPositiveButton("OK", null);

        android.app.AlertDialog dialog = builder.create();
        dialog.show();

        android.widget.TextView textView = (android.widget.TextView) dialog.findViewById(android.R.id.message);
        if (textView != null) {
            android.text.util.Linkify.addLinks(textView, android.text.util.Linkify.WEB_URLS);
        }
    }
}