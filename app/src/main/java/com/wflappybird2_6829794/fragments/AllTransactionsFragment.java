package com.wflappybird2_6829794.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.wflappybird2_6829794.R;
import com.wflappybird2_6829794.adapters.TransactionAdapter;
import com.wflappybird2_6829794.data.Transaction;
import com.wflappybird2_6829794.db.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class AllTransactionsFragment extends Fragment {

    private RecyclerView allTransactionsRecyclerView;
    private TransactionAdapter transactionAdapter;
    private List<Transaction> transactions;
    private DatabaseHelper dbHelper;
    private TextView emptyView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_all_transactions, container, false);

        dbHelper = new DatabaseHelper(getContext());
        transactions = new ArrayList<>();

        allTransactionsRecyclerView = view.findViewById(R.id.allTransactionsRecyclerView);
        emptyView = view.findViewById(R.id.emptyView);

        allTransactionsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        transactionAdapter = new TransactionAdapter(getContext(), transactions);
        allTransactionsRecyclerView.setAdapter(transactionAdapter);

        loadAllTransactions();

        return view;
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
}
