package com.example.velhadaadicao;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class RegrasActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_regras);

        // Botão Voltar
        AppCompatButton btnVoltar = findViewById(R.id.btnVoltarRegras);
        btnVoltar.setOnClickListener(v -> finish());
    }
}