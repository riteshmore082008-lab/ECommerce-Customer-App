package com.example.recycleview_assignment;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class ProductDetails extends AppCompatActivity {
    ImageView imgProduct;
    TextView txtname,txtdescription, txtprice;
    Button btncard;

    Product product;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.productdetails);

        imgProduct = findViewById(R.id.imageforproduct);
        txtname = findViewById(R.id.txtnameforproduct);
        txtdescription = findViewById(R.id.txtdescriptionforproduct);
        txtprice = findViewById(R.id.txtpriceforproduct);
        btncard = findViewById(R.id.btncard);

        int image = getIntent().getIntExtra("image",0);
        String name = getIntent().getStringExtra("name");
        String description = getIntent().getStringExtra("description");
        double price = getIntent().getDoubleExtra("price",0);

        imgProduct.setImageResource(image);
        txtname.setText(name);
        txtdescription.setText(description);
        txtprice.setText("$" + price);

        product = new Product(image, name, description, price);

        btncard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cart.cardItems.add(product);

                Toast.makeText(ProductDetails.this,
                        "Product Added To Cart",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }


}
