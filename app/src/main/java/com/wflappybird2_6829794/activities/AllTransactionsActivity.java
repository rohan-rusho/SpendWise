package com.wflappybird2_6829794.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.wflappybird2_6829794.MainActivity;
import com.wflappybird2_6829794.R;
import com.wflappybird2_6829794.adapters.TransactionAdapter;
import com.wflappybird2_6829794.data.Transaction;
import com.wflappybird2_6829794.db.DatabaseHelper;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class AllTransactionsActivity extends AppCompatActivity {

    private RecyclerView allTransactionsRecyclerView;
    private TransactionAdapter transactionAdapter;
    private List<Transaction> transactions;
    private DatabaseHelper dbHelper;
    private TextView emptyView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_transactions);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        dbHelper = new DatabaseHelper(this);
        transactions = new ArrayList<>();

        allTransactionsRecyclerView = findViewById(R.id.allTransactionsRecyclerView);
        emptyView = findViewById(R.id.emptyView);

        allTransactionsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        transactionAdapter = new TransactionAdapter(this, transactions);
        allTransactionsRecyclerView.setAdapter(transactionAdapter);

        BottomNavigationView bottomNavView = findViewById(R.id.bottomNavView);
        bottomNavView.setSelectedItemId(R.id.navigation_add_transaction);
        bottomNavView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_home) {
                startActivity(new Intent(this, MainActivity.class));
                return true;
            } else if (itemId == R.id.navigation_add_transaction) {
                // Already on the all transactions screen
                return true;
            } else if (itemId == R.id.navigation_analytics) {
                startActivity(new Intent(this, AnalyticsActivity.class));
                return true;
            }
            return false;
        });

        loadAllTransactions();
    }

    private void loadAllTransactions() {
        transactions.clear();
        transactions.addAll(dbHelper.getAllTransactions());
        transactionAdapter.notifyDataSetChanged();

        if (transactions.isEmpty()) {
            allTransactionsRecyclerView.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
        } else {
            allTransactionsRecyclerView.setVisibility(View.VISIBLE);
            emptyView.setVisibility(View.GONE);
        }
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
