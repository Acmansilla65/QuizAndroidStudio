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

public class AndroidOS extends AppCompatActivity {

    CheckBox r1an1, r1an2, r1an3;
    CheckBox r2an1, r2an2, r2an3;
    CheckBox r3an1, r3an2, r3an3;
    CheckBox r4an1, r4an2, r4an3;
    CheckBox r5an1, r5an2, r5an3;
    CheckBox r6an1, r6an2, r6an3;
    CheckBox r7an1, r7an2, r7an3;
    CheckBox r8an1, r8an2, r8an3;
    CheckBox r9an1, r9an2, r9an3;
    CheckBox r10an1, r10an2, r10an3;

    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_android_os);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainAndroid), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        r1an1 = findViewById(R.id.r1Android1);
        r1an2 = findViewById(R.id.r1Android2);
        r1an3 = findViewById(R.id.r1Android3);

        r2an1 = findViewById(R.id.r2Android1);
        r2an2 = findViewById(R.id.r2Android2);
        r2an3 = findViewById(R.id.r2Android3);

        r3an1 = findViewById(R.id.r3Android1);
        r3an2 = findViewById(R.id.r3Android2);
        r3an3 = findViewById(R.id.r3Android3);

        r4an1 = findViewById(R.id.r4Android1);
        r4an2 = findViewById(R.id.r4Android2);
        r4an3 = findViewById(R.id.r4Android3);

        r5an1 = findViewById(R.id.r5Android1);
        r5an2 = findViewById(R.id.r5Android2);
        r5an3 = findViewById(R.id.r5Android3);

        r6an1 = findViewById(R.id.r6Android1);
        r6an2 = findViewById(R.id.r6Android2);
        r6an3 = findViewById(R.id.r6Android3);

        r7an1 = findViewById(R.id.r7Android1);
        r7an2 = findViewById(R.id.r7Android2);
        r7an3 = findViewById(R.id.r7Android3);

        r8an1 = findViewById(R.id.r8Android1);
        r8an2 = findViewById(R.id.r8Android2);
        r8an3 = findViewById(R.id.r8Android3);

        r9an1 = findViewById(R.id.r9Android1);
        r9an2 = findViewById(R.id.r9Android2);
        r9an3 = findViewById(R.id.r9Android3);

        r10an1 = findViewById(R.id.r10Android1);
        r10an2 = findViewById(R.id.r10Android2);
        r10an3 = findViewById(R.id.r10Android3);

        resultado = findViewById(R.id.puntos1Android);

        respuestaUnica(r1an1, r1an2, r1an3);
        respuestaUnica(r2an1, r2an2, r2an3);
        respuestaUnica(r3an1, r3an2, r3an3);
        respuestaUnica(r4an1, r4an2, r4an3);
        respuestaUnica(r5an1, r5an2, r5an3);
        respuestaUnica(r6an1, r6an2, r6an3);
        respuestaUnica(r7an1, r7an2, r7an3);
        respuestaUnica(r8an1, r8an2, r8an3);
        respuestaUnica(r9an1, r9an2, r9an3);
        respuestaUnica(r10an1, r10an2, r10an3);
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
    public void resultadosAndroid(View v){
        double puntos = 0;
        puntos += calcularPuntos(r1an1, r1an2, r1an3);
        puntos += calcularPuntos(r2an3, r2an2, r2an1);
        puntos += calcularPuntos(r3an1, r3an2, r3an3);
        puntos += calcularPuntos(r4an2, r4an1, r4an3);
        puntos += calcularPuntos(r5an2, r5an1, r5an3);
        puntos += calcularPuntos(r6an1, r6an2, r6an3);
        puntos += calcularPuntos(r7an3, r7an2, r7an1);
        puntos += calcularPuntos(r8an1, r8an2, r8an3);
        puntos += calcularPuntos(r9an3, r9an2, r9an1);
        puntos += calcularPuntos(r10an3, r10an2, r10an1);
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