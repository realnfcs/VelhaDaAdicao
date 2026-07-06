package com.example.velhadaadicao;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Configuração da Tela Cheia (Modo Imersivo)
        WindowInsetsControllerCompat windowInsetsController =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        windowInsetsController.setSystemBarsBehavior(
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        );
        windowInsetsController.hide(WindowInsetsCompat.Type.systemBars());

        // --- NAVEGAÇÃO ENTRE TELAS ---
        // 2. Botão Começar
        AppCompatButton btnComecar = findViewById(R.id.btnComecar);
        btnComecar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Tabuleiro.class);
            startActivity(intent);
        });

        // 3. Botão Regras
        AppCompatButton btnRegras = findViewById(R.id.btnRegras);
        btnRegras.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegrasActivity.class);
            startActivity(intent);
        });
    }
}