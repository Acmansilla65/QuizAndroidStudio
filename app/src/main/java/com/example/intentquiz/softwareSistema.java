package com.example.intentquiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class softwareSistema extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_software_sistema);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainSistema), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void cambiar2(View v){
        int id = v.getId();
        if (id == R.id.b1Sistema){
            Intent intent = new Intent(this, AndroidOS.class);
            startActivity(intent);
        } else if (id == R.id.b2Sistema) {
            Intent intent = new Intent(this, Windows.class);
            startActivity(intent);
        } else if (id == R.id.b3Sistema) {
            Intent intent = new Intent(this, Linux.class);
            startActivity(intent);
        }
    }
    public void volverMenu(View v){
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}