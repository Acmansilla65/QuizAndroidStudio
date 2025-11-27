package com.example.intentquiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class softwareAplicacion extends AppCompatActivity {

    CheckBox r1ap1, r1ap2, r1ap3;
    CheckBox r2ap1, r2ap2, r2ap3;
    CheckBox r3ap1, r3ap2, r3ap3;
    CheckBox r4ap1, r4ap2, r4ap3;
    CheckBox r5ap1, r5ap2, r5ap3;
    CheckBox r6ap1, r6ap2, r6ap3;
    CheckBox r7ap1, r7ap2, r7ap3;
    CheckBox r8ap1, r8ap2, r8ap3;
    CheckBox r9ap1, r9ap2, r9ap3;
    CheckBox r10ap1, r10ap2, r10ap3;

    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_software_aplicacion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainAplicacion), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        r1ap1 = findViewById(R.id.r1Aplicacion1);
        r1ap2 = findViewById(R.id.r1Aplicacion2);
        r1ap3 = findViewById(R.id.r1Aplicacion3);

        r2ap1 = findViewById(R.id.r2Aplicacion1);
        r2ap2 = findViewById(R.id.r2Aplicacion2);
        r2ap3 = findViewById(R.id.r2Aplicacion3);

        r3ap1 = findViewById(R.id.r3Aplicacion1);
        r3ap2 = findViewById(R.id.r3Aplicacion2);
        r3ap3 = findViewById(R.id.r3Aplicacion3);

        r4ap1 = findViewById(R.id.r4Aplicacion1);
        r4ap2 = findViewById(R.id.r4Aplicacion2);
        r4ap3 = findViewById(R.id.r4Aplicacion3);

        r5ap1 = findViewById(R.id.r5Aplicacion1);
        r5ap2 = findViewById(R.id.r5Aplicacion2);
        r5ap3 = findViewById(R.id.r5Aplicacion3);

        r6ap1 = findViewById(R.id.r6Aplicacion1);
        r6ap2 = findViewById(R.id.r6Aplicacion2);
        r6ap3 = findViewById(R.id.r6Aplicacion3);

        r7ap1 = findViewById(R.id.r7Aplicacion1);
        r7ap2 = findViewById(R.id.r7Aplicacion2);
        r7ap3 = findViewById(R.id.r7Aplicacion3);

        r8ap1 = findViewById(R.id.r8Aplicacion1);
        r8ap2 = findViewById(R.id.r8Aplicacion2);
        r8ap3 = findViewById(R.id.r8Aplicacion3);

        r9ap1 = findViewById(R.id.r9Aplicacion1);
        r9ap2 = findViewById(R.id.r9Aplicacion2);
        r9ap3 = findViewById(R.id.r9Aplicacion3);

        r10ap1 = findViewById(R.id.r10Aplicacion1);
        r10ap2 = findViewById(R.id.r10Aplicacion2);
        r10ap3 = findViewById(R.id.r10Aplicacion3);

        resultado = findViewById(R.id.puntos1Aplicacion);

        respuestaUnica(r1ap1, r1ap2, r1ap3);
        respuestaUnica(r2ap1, r2ap2, r2ap3);
        respuestaUnica(r3ap1, r3ap2, r3ap3);
        respuestaUnica(r4ap1, r4ap2, r4ap3);
        respuestaUnica(r5ap1, r5ap2, r5ap3);
        respuestaUnica(r6ap1, r6ap2, r6ap3);
        respuestaUnica(r7ap1, r7ap2, r7ap3);
        respuestaUnica(r8ap1, r8ap2, r8ap3);
        respuestaUnica(r9ap1, r9ap2, r9ap3);
        respuestaUnica(r10ap1, r10ap2, r10ap3);
    }

    private void respuestaUnica(CheckBox... cajas) {
        for (CheckBox i : cajas) {
            i.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    for (CheckBox j : cajas) {
                        if (j != buttonView) {
                            j.setChecked(false);
                        }
                    }
                }
            });
        }
    }

    private double calcularPuntos(CheckBox correcta, CheckBox... incorrectas) {
        if (correcta.isChecked()) return 1.0;

        for (CheckBox i : incorrectas)
            if (i.isChecked())
                return -0.33;

        return 0;
    }
    public void resultadosAplicacion(View v){
        double puntos = 0;
        puntos += calcularPuntos(r1ap2, r1ap1, r1ap3);
        puntos += calcularPuntos(r2ap1, r2ap2, r2ap3);
        puntos += calcularPuntos(r3ap2, r3ap1, r3ap3);
        puntos += calcularPuntos(r4ap3, r4ap2, r4ap1);
        puntos += calcularPuntos(r5ap1, r5ap2, r5ap3);
        puntos += calcularPuntos(r6ap2, r6ap1, r6ap3);
        puntos += calcularPuntos(r7ap1, r7ap2, r7ap3);
        puntos += calcularPuntos(r8ap3, r8ap2, r8ap1);
        puntos += calcularPuntos(r9ap2, r9ap1, r9ap3);
        puntos += calcularPuntos(r10ap3, r10ap2, r10ap1);
        if (puntos <0){
            puntos = 0;
        }
        resultado.setText("Puntuación: " + puntos + " / 10");
    }
    public void volverMenu(View v){
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}