package com.example.recycleview_assignment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {
    Context context;
    ArrayList<Product> cartlist;

    public CartAdapter(Context context, ArrayList<Product> cartlist){
        this.context = context;
        this.cartlist = cartlist;
    }

    @NonNull
    @Override
    public CartAdapter.CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.card_item,parent,false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartAdapter.CartViewHolder holder, int position) {
        Product product = cartlist.get(position);

        holder.imgcart.setImageResource(product.getImage());
        holder.txtcartname.setText(product.getName());
        holder.txtcartprice.setText("$" + product.getPrice());

    }

    @Override
    public int getItemCount() {
        return cartlist.size();
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder{

        ImageView imgcart;
        TextView txtcartname, txtcartprice;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);

            imgcart = itemView.findViewById(R.id.imgCart);
            txtcartname = itemView.findViewById(R.id.txtCartName);
            txtcartprice = itemView.findViewById(R.id.txtCartPrice);
        }
    }
}
