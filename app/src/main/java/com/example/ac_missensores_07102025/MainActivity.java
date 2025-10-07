package com.example.ac_missensores_07102025;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvSensores;
    private Button btnActualizar;
    private SensorManager gestorSensores;
    private SensorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvSensores = findViewById(R.id.rvSensores);
        btnActualizar = findViewById(R.id.btnActualizar);

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        rvSensores.setLayoutManager(new LinearLayoutManager(this));

        cargarSensores();

        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cargarSensores();
                Toast.makeText(MainActivity.this, "Lista Actualizada", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void cargarSensores() {
        List<Sensor> lista = gestorSensores.getSensorList(Sensor.TYPE_ALL);
        List<SensorItem> sensores = new ArrayList<>();

        for (Sensor sensor : lista){
            sensores.add(new SensorItem(sensor));
        }

        adapter = new SensorAdapter(sensores);
        rvSensores.setAdapter(adapter);
    }
}
