package com.example.velhadaadicao;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class FimDeJogoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fim_de_jogo);

        View layoutFimDeJogo = findViewById(R.id.layoutFimDeJogo);
        TextView tvMensagemVitoria = findViewById(R.id.tvMensagemVitoria);
        AppCompatButton btnNovaPartida = findViewById(R.id.btnNovaPartida);
        AppCompatButton btnTelaInicial = findViewById(R.id.btnTelaInicial);

        // A MÁGICA: Recupera qual jogador venceu (enviado pelo Tabuleiro.java)
        // O ", 1" é um valor padrão caso dê erro e ele não encontre a variável
        int vencedor = getIntent().getIntExtra("VENCEDOR", 1);

        // Lógica visual baseada no vencedor
        if (vencedor == 1) {
            layoutFimDeJogo.setBackgroundColor(Color.parseColor("#54AB52")); // Verde
        } else {
            layoutFimDeJogo.setBackgroundColor(Color.parseColor("#4F80B4")); // Azul
        }

        // Atualiza a mensagem dinamicamente
        tvMensagemVitoria.setText("Parabéns Jogador " + vencedor + ", você\ndominou a matemática! Que\nmente brilhante!");

        // Ação: Começar Nova Partida (Vai direto para o tabuleiro novo)
        btnNovaPartida.setOnClickListener(v -> {
            Intent intent = new Intent(FimDeJogoActivity.this, Tabuleiro.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        // Ação: Tela Inicial (Volta para o menu)
        btnTelaInicial.setOnClickListener(v -> {
            Intent intent = new Intent(FimDeJogoActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }
}