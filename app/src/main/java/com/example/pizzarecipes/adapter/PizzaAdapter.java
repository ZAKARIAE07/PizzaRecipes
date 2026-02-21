package com.example.pizzarecipes.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.pizza.R;
import com.example.pizza.classes.Produit;

import java.util.List;
import java.util.Locale;

public class PizzaAdapter extends BaseAdapter {

    private final Context ctx;
    private final List<Produit> pizzas;

    public PizzaAdapter(Context ctx, List<Produit> pizzas) {
        this.ctx = ctx;
        this.pizzas = pizzas;
    }

    @Override
    public int getCount() {
        return pizzas.size();
    }

    @Override
    public Object getItem(int position) {
        return pizzas.get(position);
    }

    @Override
    public long getItemId(int position) {
        return pizzas.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(ctx)
                    .inflate(R.layout.row_pizza, parent, false);
        }

        ImageView img = convertView.findViewById(R.id.imgPizza);
        TextView name = convertView.findViewById(R.id.tvNom);
        TextView meta = convertView.findViewById(R.id.tvMeta);

        Produit p = pizzas.get(position);

        img.setImageResource(p.getImageRes());
        name.setText(p.getNom());
        meta.setText(String.format(Locale.getDefault(), "%s • %.2f €", p.getDuree(), p.getPrix()));

        return convertView;
    }
}
