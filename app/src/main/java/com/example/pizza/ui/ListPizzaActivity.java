package com.example.pizza.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pizza.R;
import com.example.pizza.adapter.PizzaAdapter;
import com.example.pizza.classes.Produit;
import com.example.pizza.service.ProduitService;

import java.util.List;

public class ListPizzaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_pizza);

        ListView listView = findViewById(R.id.lvPizzas);

        List<Produit> pizzas = ProduitService.getInstance().findAll();

        PizzaAdapter adapter = new PizzaAdapter(this, pizzas);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Produit selectedPizza = (Produit) parent.getItemAtPosition(position);
            Intent intent = new Intent(this, PizzaDetailActivity.class);
            intent.putExtra("pizza_id", selectedPizza.getId());
            startActivity(intent);
        });
    }
}
