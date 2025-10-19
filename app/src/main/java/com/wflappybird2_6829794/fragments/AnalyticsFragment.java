package com.wflappybird2_6829794.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.wflappybird2_6829794.R;
import com.wflappybird2_6829794.db.DatabaseHelper;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AnalyticsFragment extends Fragment {

    private PieChart expensePieChart;
    private PieChart incomePieChart;
    private DatabaseHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_analytics, container, false);

        expensePieChart = view.findViewById(R.id.expensePieChart);
        incomePieChart = view.findViewById(R.id.incomePieChart);
        dbHelper = new DatabaseHelper(getContext());

        setupPieChart(expensePieChart, "Expense Breakdown");
        setupPieChart(incomePieChart, "Income Breakdown");
        loadChartData();

        return view;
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
}
