
package com.example.recycleview_assignment;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<Product> products;
    RecyclerView recyclerView;
    ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.RecycleViewForProducts);
        products = new ArrayList<>();
        initproducts();
        adapter = new ProductAdapter(this,products);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recyclerView.setAdapter(adapter);

    }
    public boolean onCreateOptionsMenu(Menu menu){

        getMenuInflater().inflate(R.menu.main_menu,menu);

        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item){
        if(item.getItemId() == R.id.menuCard){

            Intent intent = new Intent(this, CartActivity.class);
            startActivity(intent);

            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void initproducts(){

        products = new ArrayList<>();

        products.add(new Product(
                R.drawable.ss1000rr,
                "BMW s 1000 rr",
                "1000 cc",
                38000
        ));

        products.add(new Product(
                R.drawable.f900gsa,
                "BMW F 900 GSA",
                "900 cc",
                25000
        ));

        products.add(new Product(
                R.drawable.bear650,
                "Bear 650",
                "649 cc",
                4000
        ));

        products.add(new Product(
                R.drawable.zx10r,
                "Ninja ZX 10 r",
                "1000 cc",
                25000
        ));

    }
}