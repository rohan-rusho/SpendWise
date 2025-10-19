package com.wflappybird2_6829794.activities;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.wflappybird2_6829794.MainActivity;
import com.wflappybird2_6829794.R;
import com.wflappybird2_6829794.db.DatabaseHelper;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AnalyticsActivity extends AppCompatActivity {

    private PieChart expensePieChart;
    private PieChart incomePieChart;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analytics);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        expensePieChart = findViewById(R.id.expensePieChart);
        incomePieChart = findViewById(R.id.incomePieChart);
        dbHelper = new DatabaseHelper(this);

        BottomNavigationView bottomNavView = findViewById(R.id.bottomNavView);
        bottomNavView.setSelectedItemId(R.id.navigation_analytics);
        bottomNavView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_home) {
                startActivity(new Intent(this, MainActivity.class));
                return true;
            } else if (itemId == R.id.navigation_add_transaction) {
                startActivity(new Intent(this, AllTransactionsActivity.class));
                return true;
            } else if (itemId == R.id.navigation_analytics) {
                // Already on the analytics screen
                return true;
            }
            return false;
        });

        setupPieChart(expensePieChart, "Expense Breakdown");
        setupPieChart(incomePieChart, "Income Breakdown");
        loadChartData();
    }

    private void setupPieChart(PieChart pieChart, String centerText) {
        pieChart.setUsePercentValues(true);
        pieChart.getDescription().setEnabled(false);
        pieChart.setExtraOffsets(5, 10, 5, 5);
        pieChart.setDragDecelerationFrictionCoef(0.95f);
        pieChart.setDrawHoleEnabled(true);
        pieChart.setHoleColor(Color.WHITE);
        pieChart.setTransparentCircleRadius(61f);
        pieChart.setCenterText(centerText);
        pieChart.setCenterTextSize(16f);
    }

    private void loadChartData() {
        // Load expense data
        Map<String, Double> categoryExpenses = dbHelper.getCategoryExpenses();
        List<PieEntry> expenseEntries = new ArrayList<>();
        for (Map.Entry<String, Double> entry : categoryExpenses.entrySet()) {
            expenseEntries.add(new PieEntry(entry.getValue().floatValue(), entry.getKey()));
        }

        PieDataSet expenseDataSet = new PieDataSet(expenseEntries, "");
        expenseDataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        PieData expenseData = new PieData(expenseDataSet);
        expenseData.setValueTextSize(12f);
        expenseData.setValueTextColor(Color.BLACK);
        expensePieChart.setData(expenseData);
        expensePieChart.invalidate();

        // Load income data
        Map<String, Double> categoryIncomes = dbHelper.getCategoryIncomes();
        List<PieEntry> incomeEntries = new ArrayList<>();
        for (Map.Entry<String, Double> entry : categoryIncomes.entrySet()) {
            incomeEntries.add(new PieEntry(entry.getValue().floatValue(), entry.getKey()));
        }

        PieDataSet incomeDataSet = new PieDataSet(incomeEntries, "");
        incomeDataSet.setColors(ColorTemplate.JOYFUL_COLORS);
        PieData incomeData = new PieData(incomeDataSet);
        incomeData.setValueTextSize(12f);
        incomeData.setValueTextColor(Color.BLACK);
        incomePieChart.setData(incomeData);
        incomePieChart.invalidate();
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
