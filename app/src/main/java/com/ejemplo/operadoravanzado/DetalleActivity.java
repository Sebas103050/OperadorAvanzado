package com.ejemplo.operadoravanzado;

import static android.content.Intent.getIntent;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetalleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);


        TextView tvOp = findViewById(R.id.tvDetalleOperacion);
        TextView tvA = findViewById(R.id.tvDetalleA);
        TextView tvB = findViewById(R.id.tvDetalleB);
        TextView tvRes = findViewById(R.id.tvDetalleResultado);
        ImageView ivDetalle = findViewById(R.id.ivDetalleIcono);


        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String op = extras.getString("OPERACION");
            double a = extras.getDouble("VAL_A");
            double b = extras.getDouble("VAL_B");
            double res = extras.getDouble("RESULTADO");

            tvOp.setText("Operación: " + op);
            tvA.setText("Valor A: " + a);
            tvB.setText("Valor B: " + b);
            tvRes.setText("Resultado Final: " + res);


            switch (op) {
                case "POTENCIA": ivDetalle.setImageResource(R.drawable.ic_bolt); break;
                case "MODULO": ivDetalle.setImageResource(R.drawable.ic_percent); break;
                case "MAXIMO": ivDetalle.setImageResource(R.drawable.ic_arrow_up); break;
            }
        }

        findViewById(R.id.btnRegresar).setOnClickListener(v -> finish());
    }
}