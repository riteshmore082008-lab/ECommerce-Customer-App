package com.example.recycleview_assignment;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class CartActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    TextView txtTotal;
    CartAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_card);

        recyclerView = findViewById(R.id.recyclercard);
        txtTotal = findViewById(R.id.txtTotal);
        adapter = new CartAdapter(this,Cart.cardItems);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        double total = 0;

        for (Product product: Cart.cardItems){
            total += product.getPrice();
        }
        txtTotal.setText("Total : $" + total);
    }
}
