package com.wflappybird2_6829794.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.wflappybird2_6829794.R;
import com.wflappybird2_6829794.activities.AddTransactionActivity;
import com.wflappybird2_6829794.activities.AllTransactionsActivity;
import com.wflappybird2_6829794.adapters.TransactionAdapter;
import com.wflappybird2_6829794.data.Transaction;
import com.wflappybird2_6829794.db.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HomeFragment extends Fragment {

    private RecyclerView transactionsRecyclerView;
    private TransactionAdapter transactionAdapter;
    private List<Transaction> transactions;
    private DatabaseHelper dbHelper;
    private TextView balanceTextView, emptyView, viewAllTextView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        dbHelper = new DatabaseHelper(getContext());
        transactions = new ArrayList<>();

        balanceTextView = view.findViewById(R.id.balanceTextView);
        transactionsRecyclerView = view.findViewById(R.id.transactionsRecyclerView);
        emptyView = view.findViewById(R.id.emptyView);
        viewAllTextView = view.findViewById(R.id.viewAllTextView);
        Button addIncomeButton = view.findViewById(R.id.addIncomeButton);
        Button addExpenseButton = view.findViewById(R.id.addExpenseButton);

        transactionsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        transactionAdapter = new TransactionAdapter(getContext(), transactions);
        transactionsRecyclerView.setAdapter(transactionAdapter);

        addIncomeButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AddTransactionActivity.class);
            intent.putExtra("transactionType", "income");
            startActivity(intent);
        });

        addExpenseButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AddTransactionActivity.class);
            intent.putExtra("transactionType", "expense");
            startActivity(intent);
        });

        viewAllTextView.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), AllTransactionsActivity.class));
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadRecentTransactions();
        updateBalance();
    }

    private void loadRecentTransactions() {
        transactions.clear();
        transactions.addAll(dbHelper.getRecentTransactions());
        transactionAdapter.notifyDataSetChanged();

        if (transactions.isEmpty()) {
            transactionsRecyclerView.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
        } else {
            transactionsRecyclerView.setVisibility(View.VISIBLE);
            emptyView.setVisibility(View.GONE);
        }
    }

    private void updateBalance() {
        double totalIncome = dbHelper.getTotalIncome();
        double totalExpense = dbHelper.getTotalExpense();
        double balance = totalIncome - totalExpense;

        balanceTextView.setText(String.format(Locale.getDefault(), "$%.2f", balance));
    }
}
