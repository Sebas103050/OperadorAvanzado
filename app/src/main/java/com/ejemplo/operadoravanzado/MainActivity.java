package com.ejemplo.operadoravanzado;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNumA, etNumB;
    private TextView tvResultado;
    private ImageView ivOperacion;
    private String operacionSeleccionada = "";
    private Double valA, valB, resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        etNumA = findViewById(R.id.etNumA);
        etNumB = findViewById(R.id.etNumB);
        tvResultado = findViewById(R.id.tvResultado);
        ivOperacion = findViewById(R.id.ivOperacion);


        findViewById(R.id.btnPotencia).setOnClickListener(v -> calcular("POTENCIA"));
        findViewById(R.id.btnModulo).setOnClickListener(v -> calcular("MODULO"));
        findViewById(R.id.btnMaximo).setOnClickListener(v -> calcular("MAXIMO"));

        findViewById(R.id.btnLimpiar).setOnClickListener(v -> limpiar());

        findViewById(R.id.btnVerDetalle).setOnClickListener(v -> {
            if (resultado != null) {
                enviarDetalle();
            } else {
                Toast.makeText(this, "Realiza una operación primero", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void calcular(String tipo) {
        try {
            valA = Double.parseDouble(etNumA.getText().toString());
            valB = Double.parseDouble(etNumB.getText().toString());
            operacionSeleccionada = tipo;

            switch (tipo) {
                case "POTENCIA":
                    resultado = Math.pow(valA, valB);
                    ivOperacion.setImageResource(R.drawable.ic_bolt); // Rayo
                    break;
                case "MODULO":
                    if (valB == 0) {
                        Toast.makeText(this, "B no puede ser 0", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    resultado = valA % valB;
                    ivOperacion.setImageResource(R.drawable.ic_percent); // %
                    break;
                case "MAXIMO":
                    resultado = Math.max(valA, valB);
                    ivOperacion.setImageResource(R.drawable.ic_arrow_up); // ↑
                    break;
            }
            tvResultado.setText("Resultado: " + resultado);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingresa números válidos", Toast.LENGTH_SHORT).show();
        }
    }

    private void limpiar() {
        etNumA.setText("");
        etNumB.setText("");
        tvResultado.setText("");
        ivOperacion.setImageDrawable(null);
        resultado = null;
    }

    private void enviarDetalle() {
        Intent intent = new Intent(this, DetalleActivity.class);
        intent.putExtra("OPERACION", operacionSeleccionada);
        intent.putExtra("VAL_A", valA);
        intent.putExtra("VAL_B", valB);
        intent.putExtra("RESULTADO", resultado);
        startActivity(intent);
    }
}