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

public class Windows extends AppCompatActivity {

    CheckBox r1w1, r1w2, r1w3;
    CheckBox r2w1, r2w2, r2w3;
    CheckBox r3w1, r3w2, r3w3;
    CheckBox r4w1, r4w2, r4w3;
    CheckBox r5w1, r5w2, r5w3;
    CheckBox r6w1, r6w2, r6w3;
    CheckBox r7w1, r7w2, r7w3;
    CheckBox r8w1, r8w2, r8w3;
    CheckBox r9w1, r9w2, r9w3;
    CheckBox r10w1, r10w2, r10w3;

    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_windows);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainWindows), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        r1w1 = findViewById(R.id.r1Windows1);
        r1w2 = findViewById(R.id.r1Windows2);
        r1w3 = findViewById(R.id.r1Windows3);

        r2w1 = findViewById(R.id.r2Windows1);
        r2w2 = findViewById(R.id.r2Windows2);
        r2w3 = findViewById(R.id.r2Windows3);

        r3w1 = findViewById(R.id.r3Windows1);
        r3w2 = findViewById(R.id.r3Windows2);
        r3w3 = findViewById(R.id.r3Windows3);

        r4w1 = findViewById(R.id.r4Windows1);
        r4w2 = findViewById(R.id.r4Windows2);
        r4w3 = findViewById(R.id.r4Windows3);

        r5w1 = findViewById(R.id.r5Windows1);
        r5w2 = findViewById(R.id.r5Windows2);
        r5w3 = findViewById(R.id.r5Windows3);

        r6w1 = findViewById(R.id.r6Windows1);
        r6w2 = findViewById(R.id.r6Windows2);
        r6w3 = findViewById(R.id.r6Windows3);

        r7w1 = findViewById(R.id.r7Windows1);
        r7w2 = findViewById(R.id.r7Windows2);
        r7w3 = findViewById(R.id.r7Windows3);

        r8w1 = findViewById(R.id.r8Windows1);
        r8w2 = findViewById(R.id.r8Windows2);
        r8w3 = findViewById(R.id.r8Windows3);

        r9w1 = findViewById(R.id.r9Windows1);
        r9w2 = findViewById(R.id.r9Windows2);
        r9w3 = findViewById(R.id.r9Windows3);

        r10w1 = findViewById(R.id.r10Windows1);
        r10w2 = findViewById(R.id.r10Windows2);
        r10w3 = findViewById(R.id.r10Windows3);

        resultado = findViewById(R.id.puntos1Windows);

        respuestaUnica(r1w1, r1w2, r1w3);
        respuestaUnica(r2w1, r2w2, r2w3);
        respuestaUnica(r3w1, r3w2, r3w3);
        respuestaUnica(r4w1, r4w2, r4w3);
        respuestaUnica(r5w1, r5w2, r5w3);
        respuestaUnica(r6w1, r6w2, r6w3);
        respuestaUnica(r7w1, r7w2, r7w3);
        respuestaUnica(r8w1, r8w2, r8w3);
        respuestaUnica(r9w1, r9w2, r9w3);
        respuestaUnica(r10w1, r10w2, r10w3);
    }

    private void respuestaUnica(CheckBox... cajas) {
        for (CheckBox i : cajas) {
            i.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    for (CheckBox j : cajas) {
                        if (j != buttonView) j.setChecked(false);
                    }
                }
            });
        }
    }

    private double calcularPuntos(CheckBox correcta, CheckBox... incorrectas) {
        if (correcta.isChecked()) return 1.0;

        for (CheckBox c : incorrectas)
            if (c.isChecked()) return -0.33;

        return 0;
    }

    public void resultadosWindows(View v) {
        double puntos = 0;

        puntos += calcularPuntos(r1w2, r1w1, r1w3);
        puntos += calcularPuntos(r2w1, r2w2, r2w3);
        puntos += calcularPuntos(r3w3, r3w2, r3w1);
        puntos += calcularPuntos(r4w2, r4w1, r4w3);
        puntos += calcularPuntos(r5w3, r5w2, r5w1);
        puntos += calcularPuntos(r6w2, r6w1, r6w3);
        puntos += calcularPuntos(r7w1, r7w2, r7w3);
        puntos += calcularPuntos(r8w1, r8w2, r8w3);
        puntos += calcularPuntos(r9w2, r9w3, r9w1);
        puntos += calcularPuntos(r10w3, r10w2, r10w1);

        if (puntos < 0) puntos = 0;

        resultado.setText("Puntuación: " + puntos + " / 10");
    }

    public void volverMenu(View v) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}
