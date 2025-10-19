package com.wflappybird2_6829794.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.wflappybird2_6829794.MainActivity;
import com.wflappybird2_6829794.R;
import com.wflappybird2_6829794.data.Transaction;
import com.wflappybird2_6829794.db.DatabaseHelper;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class AddTransactionActivity extends AppCompatActivity {

    private EditText amountEditText, noteEditText;
    private RadioGroup typeRadioGroup;
    private Spinner categorySpinner;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        dbHelper = new DatabaseHelper(this);

        amountEditText = findViewById(R.id.amountEditText);
        noteEditText = findViewById(R.id.noteEditText);
        typeRadioGroup = findViewById(R.id.typeRadioGroup);
        categorySpinner = findViewById(R.id.categorySpinner);
        Button saveButton = findViewById(R.id.saveButton);

        BottomNavigationView bottomNavView = findViewById(R.id.bottomNavView);
        bottomNavView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_home) {
                startActivity(new Intent(this, MainActivity.class));
                return true;
            } else if (itemId == R.id.navigation_add_transaction) {
                startActivity(new Intent(this, AllTransactionsActivity.class));
                return true;
            } else if (itemId == R.id.navigation_analytics) {
                startActivity(new Intent(this, AnalyticsActivity.class));
                return true;
            }
            return false;
        });

        // Populate spinner
        String[] categories = {"Food", "Transport", "Salary", "Shopping", "Health", "Entertainment"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(adapter);

        // Pre-select transaction type
        String transactionType = getIntent().getStringExtra("transactionType");
        if (transactionType != null) {
            if (transactionType.equals("income")) {
                ((RadioButton) findViewById(R.id.incomeRadioButton)).setChecked(true);
            } else {
                ((RadioButton) findViewById(R.id.expenseRadioButton)).setChecked(true);
            }
        }

        saveButton.setOnClickListener(v -> saveTransaction());
    }

    private void saveTransaction() {
        String amountStr = amountEditText.getText().toString();
        if (amountStr.isEmpty()) {
            Toast.makeText(this, "Please enter an amount", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(amountStr);
        String note = noteEditText.getText().toString();
        String category = categorySpinner.getSelectedItem().toString();

        int selectedTypeId = typeRadioGroup.getCheckedRadioButtonId();
        RadioButton selectedRadioButton = findViewById(selectedTypeId);
        String type = selectedRadioButton.getText().toString().toLowerCase();

        long date = System.currentTimeMillis();

        Transaction transaction = new Transaction(0, amount, type, category, note, date);
        dbHelper.addTransaction(transaction);

        finish();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
