package com.example.alkewallet.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alkewallet.R;
import com.example.alkewallet.adapter.ExpenseAdapter;
import com.example.alkewallet.domain.GastosDomain;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ExpenseAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Configurar los botones
        findViewById(R.id.btn_send).setOnClickListener(v ->
                startActivity(new Intent(this, SendMoneyActivity.class)));

        findViewById(R.id.btn_request).setOnClickListener(v ->
                startActivity(new Intent(this, RequestMoneyActivity.class)));

        findViewById(R.id.img_profile).setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        // Configurar el RecyclerView de transacciones
        recyclerView = findViewById(R.id.view_expenses);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Crear la lista de transacciones
        ArrayList<GastosDomain> transacciones = crearTransacciones();

        // Configurar el adaptador
        adapter = new ExpenseAdapter(transacciones);
        recyclerView.setAdapter(adapter);
    }

    // transacciones
    private ArrayList<GastosDomain> crearTransacciones() {
        ArrayList<GastosDomain> lista = new ArrayList<>();

        // Agregar transacciones variadas (nombre, fecha, cantidad, imagen, esIngreso)

        // INGRESOS (verde, +)
        lista.add(new GastosDomain(
                "María González",
                "30 Enero 2025",
                150.000 ,
                R.drawable.usuaria,  // Imagen de mujer
                true  // Es ingreso
        ));

        lista.add(new GastosDomain(
                "Transferencia recibida",
                "28 Enero 2025",
                32.2500 ,
                R.drawable.wallet,  // Imagen de billetera
                true  // Es ingreso
        ));

        // GASTOS (rojo, -)
        lista.add(new GastosDomain(
                "McDonald's",
                "27 Enero 2025",
                4.5900 ,
                R.drawable.mcdonald,  // Imagen de McDonald's
                false  // Es gasto
        ));

        lista.add(new GastosDomain(
                "Cine",
                "25 Enero 2025",
                5.0000 ,
                R.drawable.cinema,  // Imagen de cine
                false  // Es gasto
        ));

        lista.add(new GastosDomain(
                "Supermercado",
                "24 Enero 2025",
                15.6750 ,
                R.drawable.market,  // Imagen de mercado
                false  // Es gasto
        ));

        lista.add(new GastosDomain(
                "Restaurante",
                "22 Enero 2025",
                8.950 ,
                R.drawable.resturant,  // Imagen de restaurante
                false  // Es gasto
        ));

        lista.add(new GastosDomain(
                "Carlos Ruiz",
                "20 Enero 2025",
                500.000 ,
                R.drawable.men,  // Imagen de hombre
                true  // Es ingreso
        ));

        lista.add(new GastosDomain(
                "Pago de servicio",
                "18 Enero 2025",
                25.0000 ,
                R.drawable.trade,  // Imagen de comercio
                false  // Es gasto
        ));

        return lista;
    }
}