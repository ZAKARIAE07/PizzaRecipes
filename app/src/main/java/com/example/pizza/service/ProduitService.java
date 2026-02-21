package com.example.pizza.service;

import com.example.pizza.R;
import com.example.pizza.classes.Produit;
import com.example.pizza.dao.IDao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProduitService implements IDao<Produit> {

    private static ProduitService INSTANCE;
    private final List<Produit> data = new ArrayList<>();

    private ProduitService() {
        seed();
    }

    public static ProduitService getInstance() {
        if (INSTANCE == null)
            INSTANCE = new ProduitService();
        return INSTANCE;
    }

    private void seed() {

        data.add(new Produit(
                "SPINACH PIZZA",
                2.0,
                R.drawable.pizza1,
                "25 min",
                "Epinards, fromage, sauce",
                "Pizza légère et délicieuse",
                "1. Préparer la pâte\n2. Ajouter les ingrédients\n3. Cuire"));

        data.add(new Produit(
                "DEEP DISH PIZZA",
                4.5,
                R.drawable.pizza2,
                "45 min",
                "Fromage, viande, sauce tomate",
                "Pizza épaisse style Chicago",
                "1. Préparer la pâte\n2. Garnir\n3. Cuire"));

        data.add(new Produit(
                "HOMEMADE PIZZA",
                3.5,
                R.drawable.pizza3,
                "50 min",
                "Tomates, fromage, olives",
                "Pizza maison traditionnelle",
                "1. Préparer la pâte\n2. Ajouter garniture\n3. Cuire"));

        data.add(new Produit(
                "PESTO CHICKEN PIZZA",
                3.0,
                R.drawable.pizza4,
                "50 min",
                "Poulet, pesto, fromage",
                "Pizza au pesto et poulet",
                "1. Cuire poulet\n2. Ajouter pesto\n3. Cuire"));
    }

    @Override
    public Produit create(Produit p) {
        data.add(p);
        return p;
    }

    @Override
    public Produit update(Produit p) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == p.getId()) {
                data.set(i, p);
                return p;
            }
        }
        return null;
    }

    @Override
    public boolean delete(long id) {
        return data.removeIf(x -> x.getId() == id);
    }

    @Override
    public Produit findById(long id) {
        for (Produit p : data)
            if (p.getId() == id)
                return p;
        return null;
    }

    @Override
    public List<Produit> findAll() {
        return Collections.unmodifiableList(data);
    }
}
