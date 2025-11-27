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

public class Linux extends AppCompatActivity {

    CheckBox r1l1, r1l2, r1l3;
    CheckBox r2l1, r2l2, r2l3;
    CheckBox r3l1, r3l2, r3l3;
    CheckBox r4l1, r4l2, r4l3;
    CheckBox r5l1, r5l2, r5l3;
    CheckBox r6l1, r6l2, r6l3;
    CheckBox r7l1, r7l2, r7l3;
    CheckBox r8l1, r8l2, r8l3;
    CheckBox r9l1, r9l2, r9l3;
    CheckBox r10l1, r10l2, r10l3;

    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_linux);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainLinux), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        r1l1 = findViewById(R.id.r1Linux1);
        r1l2 = findViewById(R.id.r1Linux2);
        r1l3 = findViewById(R.id.r1Linux3);

        r2l1 = findViewById(R.id.r2Linux1);
        r2l2 = findViewById(R.id.r2Linux2);
        r2l3 = findViewById(R.id.r2Linux3);

        r3l1 = findViewById(R.id.r3Linux1);
        r3l2 = findViewById(R.id.r3Linux2);
        r3l3 = findViewById(R.id.r3Linux3);

        r4l1 = findViewById(R.id.r4Linux1);
        r4l2 = findViewById(R.id.r4Linux2);
        r4l3 = findViewById(R.id.r4Linux3);

        r5l1 = findViewById(R.id.r5Linux1);
        r5l2 = findViewById(R.id.r5Linux2);
        r5l3 = findViewById(R.id.r5Linux3);

        r6l1 = findViewById(R.id.r6Linux1);
        r6l2 = findViewById(R.id.r6Linux2);
        r6l3 = findViewById(R.id.r6Linux3);

        r7l1 = findViewById(R.id.r7Linux1);
        r7l2 = findViewById(R.id.r7Linux2);
        r7l3 = findViewById(R.id.r7Linux3);

        r8l1 = findViewById(R.id.r8Linux1);
        r8l2 = findViewById(R.id.r8Linux2);
        r8l3 = findViewById(R.id.r8Linux3);

        r9l1 = findViewById(R.id.r9Linux1);
        r9l2 = findViewById(R.id.r9Linux2);
        r9l3 = findViewById(R.id.r9Linux3);

        r10l1 = findViewById(R.id.r10Linux1);
        r10l2 = findViewById(R.id.r10Linux2);
        r10l3 = findViewById(R.id.r10Linux3);

        resultado = findViewById(R.id.puntos1Linux);

        respuestaUnica(r1l1, r1l2, r1l3);
        respuestaUnica(r2l1, r2l2, r2l3);
        respuestaUnica(r3l1, r3l2, r3l3);
        respuestaUnica(r4l1, r4l2, r4l3);
        respuestaUnica(r5l1, r5l2, r5l3);
        respuestaUnica(r6l1, r6l2, r6l3);
        respuestaUnica(r7l1, r7l2, r7l3);
        respuestaUnica(r8l1, r8l2, r8l3);
        respuestaUnica(r9l1, r9l2, r9l3);
        respuestaUnica(r10l1, r10l2, r10l3);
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

        for (CheckBox c : incorrectas)
            if (c.isChecked())
                return -0.33;

        return 0;
    }
    public void resultadosLinux(View v){
        double puntos = 0;
        puntos += calcularPuntos(r1l2, r1l1, r1l3);
        puntos += calcularPuntos(r2l2, r2l1, r2l3);
        puntos += calcularPuntos(r3l3, r3l2, r3l1);
        puntos += calcularPuntos(r4l1, r4l2, r4l3);
        puntos += calcularPuntos(r5l1, r5l2, r5l3);
        puntos += calcularPuntos(r6l1, r6l2, r6l3);
        puntos += calcularPuntos(r7l3, r7l2, r7l1);
        puntos += calcularPuntos(r8l2, r8l1, r8l3);
        puntos += calcularPuntos(r9l3, r9l2, r9l1);
        puntos += calcularPuntos(r10l1, r10l2, r10l3);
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