package com.example.recycleview_assignment;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {
    Context context;
    ArrayList<Product> productlist;


    public ProductAdapter(Context context, ArrayList<Product> productlist){
        this.context = context;
        this.productlist = productlist;
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder{

        ImageView imgproduct;
        TextView txtname, txtdescription, txtprice;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);

            imgproduct = itemView.findViewById(R.id.imageproduct);
            txtname = itemView.findViewById(R.id.txtnameproduct);
            txtdescription = itemView.findViewById(R.id.txtdescriptionproduct);
            txtprice = itemView.findViewById(R.id.txtpriceproduct);
        }
    }

    @NonNull
    @Override
    public ProductAdapter.ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.product,parent,false);

        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductAdapter.ProductViewHolder holder, int position) {

        Product product = productlist.get(position);

        holder.imgproduct.setImageResource(product.getImage());
        holder.txtname.setText(product.getName());
        holder.txtdescription.setText(product.getDescription());
        holder.txtprice.setText("$" + product.getPrice());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ProductDetails.class);

                intent.putExtra("image",product.getImage());
                intent.putExtra("name",product.getName());
                intent.putExtra("description",product.getDescription());
                intent.putExtra("price",product.getPrice());

                context.startActivity(intent);
            }
        });


    }

    @Override
    public int getItemCount() {
        return productlist.size();
    }
}
