package com.example.ac_missensores_07102025;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.SensorViewHolder> {

    private List<SensorItem> sensores;

    public SensorAdapter(List<SensorItem> sensores) {
        this.sensores = sensores;
    }

    @NonNull
    @Override
    public SensorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.sensor_item, parent, false);
        return new SensorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SensorViewHolder holder, int position) {
        SensorItem sensor = sensores.get(position);
        holder.tvNombre.setText(sensor.getNombre());
        holder.tvTipo.setText("Tipo: " + sensor.getTipo());
        holder.tvFabricante.setText("Fabricante: " + sensor.getFabricante());
        holder.tvRango.setText("Rango máximo: " + sensor.getRango());
        holder.tvPotencia.setText("Pontencia: " + sensor.getPotencia() + "mA");
    }

    @Override
    public int getItemCount() {
        return sensores.size();
    }

    static class SensorViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvTipo, tvFabricante, tvRango, tvPotencia;

        public SensorViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvTipo = itemView.findViewById(R.id.tvTipo);
            tvFabricante = itemView.findViewById(R.id.tvFabricante);
            tvRango = itemView.findViewById(R.id.tvRango);
            tvPotencia = itemView.findViewById(R.id.tvPotencia);
        }
    }
}
