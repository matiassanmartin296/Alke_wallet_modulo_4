package com.example.alkewallet.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alkewallet.R;
import com.example.alkewallet.domain.GastosDomain;

import java.util.ArrayList;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ViewHolder> {

    private ArrayList<GastosDomain> items;  // Lista de transacciones
    private Context context;

    // Constructor
    public ExpenseAdapter(ArrayList<GastosDomain> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflar (crear) el layout de cada item
        context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.item_transaccion, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Obtener la transacción actual
        GastosDomain transaccion = items.get(position);

        // Poner los datos en las vistas
        holder.nombreTxt.setText(transaccion.getNombre());
        holder.fechaTxt.setText(transaccion.getFecha());
        holder.imagenTransaccion.setImageResource(transaccion.getImagenId());

        // Configurar la cantidad y el color según sea ingreso o gasto
        if (transaccion.isEsIngreso()) {
            // Es un ingreso (color verde, flecha arriba, signo +)
            holder.cantidadTxt.setText("+ $" + String.format("%.2f", transaccion.getCantidad()));
            holder.cantidadTxt.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
            holder.imagenTipo.setImageResource(android.R.drawable.arrow_up_float);
            holder.imagenTipo.setColorFilter(context.getResources().getColor(android.R.color.holo_green_dark));
        } else {
            // Es un GASTO (color rojo, flecha abajo, signo -)
            holder.cantidadTxt.setText("- $" + String.format("%.2f", transaccion.getCantidad()));
            holder.cantidadTxt.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
            holder.imagenTipo.setImageResource(android.R.drawable.arrow_down_float);
            holder.imagenTipo.setColorFilter(context.getResources().getColor(android.R.color.holo_red_dark));
        }
    }

    @Override
    public int getItemCount() {
        return items.size();  // Cantidad total de transacciones
    }

    // ViewHolder: Clase que "sostiene" las vistas de cada item
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView nombreTxt, fechaTxt, cantidadTxt;
        ImageView imagenTransaccion, imagenTipo;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // Conectar las vistas con el XML
            nombreTxt = itemView.findViewById(R.id.tv_nombre);
            fechaTxt = itemView.findViewById(R.id.tv_fecha);
            cantidadTxt = itemView.findViewById(R.id.tv_cantidad);
            imagenTransaccion = itemView.findViewById(R.id.img_transaccion);
            imagenTipo = itemView.findViewById(R.id.img_tipo);
        }
    }
}