package com.example.velhadaadicao;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.media.SoundPool;
import android.media.AudioAttributes;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class Tabuleiro extends AppCompatActivity {

    private Button[][] tabuleiro = new Button[4][4];
    private Button[] numeros = new Button[6];
    private TextView tvInfo;
    private View painelInferior;

    // NOVO: Declaração das imagens de fundo para cada jogador
    private ImageView imgP1Cubo, imgP1Prisma, imgP1Adicao;
    private ImageView imgP2Cubo2, imgP2Hexagono, imgP2Adicao;

    private int jogadorAtual = 1;
    private int numeroSelecionado = -1;
    private int ultimoNumeroJogador1 = -1;
    private int ultimoNumeroJogador2 = -1;
    private SoundPool soundPool;
    private int somCliqueCelula, somAcerto, somErro, somVitoria;
    private boolean primeiraRodadaJogador1 = true;
    private boolean primeiraRodadaJogador2 = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabuleiro);

        tvInfo = findViewById(R.id.tvInfo);
        painelInferior = findViewById(R.id.painelInferior);

        // NOVO: Vinculando as imagens do XML com o Java
        // Grupo Jogador 1
        imgP1Adicao = findViewById(R.id.imageView);
        imgP1Cubo = findViewById(R.id.imageView2);
        imgP1Prisma = findViewById(R.id.imageView3);

        // Grupo Jogador 2
        imgP2Cubo2 = findViewById(R.id.imageView4);
        imgP2Hexagono = findViewById(R.id.imageView6);
        imgP2Adicao = findViewById(R.id.imageView8);

        TextView btnVoltar = findViewById(R.id.btnVoltar);
        btnVoltar.setOnClickListener(v -> mostrarDialogoCancelarPartida());

        inicializarSoundPool();
        inicializarTabuleiro();
        inicializarNumeros();

        tvInfo.setText("Jogador 1:\nEscolha um\nnúmero no marcador");

        // NOVO: Chama a função para esconder os ícones do P2 e mostrar os do P1 logo ao iniciar a tela
        atualizarElementosVisuais();
    }

    // NOVO: Método que controla a visibilidade das imagens do fundo e a cor do painel
    private void atualizarElementosVisuais() {
        if (jogadorAtual == 1) {
            // Painel Verde
            painelInferior.setBackgroundColor(Color.parseColor("#54AB52"));

            // Mostra os ícones do Jogador 1
            imgP1Adicao.setVisibility(View.VISIBLE);
            imgP1Cubo.setVisibility(View.VISIBLE);
            imgP1Prisma.setVisibility(View.VISIBLE);

            // Esconde os ícones do Jogador 2
            imgP2Adicao.setVisibility(View.GONE);
            imgP2Cubo2.setVisibility(View.GONE);
            imgP2Hexagono.setVisibility(View.GONE);

        } else {
            // Painel Azul
            painelInferior.setBackgroundColor(Color.parseColor("#4F80B4"));

            // Esconde os ícones do Jogador 1
            imgP1Adicao.setVisibility(View.GONE);
            imgP1Cubo.setVisibility(View.GONE);
            imgP1Prisma.setVisibility(View.GONE);

            // Mostra os ícones do Jogador 2
            imgP2Adicao.setVisibility(View.VISIBLE);
            imgP2Cubo2.setVisibility(View.VISIBLE);
            imgP2Hexagono.setVisibility(View.VISIBLE);
        }
    }

    private void inicializarSoundPool() {
        AudioAttributes audioAttributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build();
        soundPool = new SoundPool.Builder()
                .setMaxStreams(5)
                .setAudioAttributes(audioAttributes)
                .build();
        somCliqueCelula = soundPool.load(this, R.raw.clique_celula, 1);
        somAcerto = soundPool.load(this, R.raw.acerto, 1);
        somErro = soundPool.load(this, R.raw.erro, 1);
        somVitoria = soundPool.load(this, R.raw.vitoria, 1);
    }

    private void tocarSom(int somId) {
        soundPool.play(somId, 1f, 1f, 0, 0, 1f);
    }

    private void inicializarTabuleiro() {
        int[] numerosValidos = gerarNumerosValidos();
        embaralharNumeros(numerosValidos);
        int index = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int id = getResources().getIdentifier("btnCell" + (i * 4 + j + 1), "id", getPackageName());
                tabuleiro[i][j] = findViewById(id);
                tabuleiro[i][j].setText(String.valueOf(numerosValidos[index++]));
                tabuleiro[i][j].setOnClickListener(this::clicarCelula);
            }
        }
    }

    private void inicializarNumeros() {
        for (int i = 0; i < 6; i++) {
            int id = getResources().getIdentifier("btnNum" + (i + 1), "id", getPackageName());
            numeros[i] = findViewById(id);

            final int num = i + 1;
            numeros[i].setOnClickListener(v -> selecionarNumeroMarcador(num));
        }
    }

    private int[] gerarNumerosValidos() {
        Random rand = new Random();
        int[] nums = new int[16];
        for (int i = 0; i < 16; i++) {
            nums[i] = rand.nextInt(9) + 3; // 3 a 11
        }
        return nums;
    }

    private void embaralharNumeros(int[] array) {
        Random rand = new Random();
        for (int i = 0; i < array.length; i++) {
            int j = rand.nextInt(array.length);
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    private void selecionarNumeroMarcador(int numero) {
        // 1º PASSO: Tocar o som instantaneamente!
        tocarSom(somCliqueCelula);

        // 2º PASSO: Executar a lógica
        numeroSelecionado = numero;

        if (jogadorAtual == 1) {
            ultimoNumeroJogador1 = numero;
        } else {
            ultimoNumeroJogador2 = numero;
        }

        // 3º PASSO: Atualizar a Interface Gráfica (UI)
        atualizarMarcadores();
        tvInfo.setText("Jogador " + jogadorAtual + ":\nEscolha uma\ncélula no \ntabuleiro");
    }

    private void atualizarMarcadores() {
        for (int i = 0; i < 6; i++) {
            Button btn = numeros[i];
            int valor = i + 1;

            btn.setBackgroundResource(R.drawable.bg_btn_marcador_roxo);

            if (valor == ultimoNumeroJogador1) {
                btn.setBackgroundResource(R.drawable.bg_btn_jogador1_verde);
            }
            if (valor == ultimoNumeroJogador2) {
                btn.setBackgroundResource(R.drawable.bg_btn_jogador2_azul);
            }
        }
    }

    private void clicarCelula(View view) {
        if (numeroSelecionado == -1) {
            // Dica: Você pode adicionar um som de erro leve aqui também se quiser!
            tvInfo.setText("Escolha um\nnúmero antes\nde jogar!");
            return;
        }

        Button btn = (Button) view;

        if (!btn.isEnabled()) {
            tvInfo.setText("Esta célula\njá foi utilizada!");
            return;
        }

        int valorCelula = Integer.parseInt(btn.getText().toString());
        boolean jogadaValida = false;
        int esperado;

        if (jogadorAtual == 1 && primeiraRodadaJogador1) {
            if (valorCelula == numeroSelecionado) {
                jogadaValida = true;
                primeiraRodadaJogador1 = false;
            } else {
                tocarSom(somErro); // Toca ANTES de criar o alerta
                mostrarMensagem("Jogada inválida", "Jogador 1 deve jogar no número " + numeroSelecionado);
                return;
            }
        } else if (jogadorAtual == 2 && primeiraRodadaJogador2) {
            esperado = numeroSelecionado + ultimoNumeroJogador1;
            if (valorCelula == esperado) {
                jogadaValida = true;
                primeiraRodadaJogador2 = false;
            } else {
                tocarSom(somErro); // Toca ANTES de criar o alerta
                mostrarMensagem("Jogada inválida", "Jogador 2 deve jogar no número " + esperado);
                return;
            }
        } else {
            esperado = (jogadorAtual == 1 ? ultimoNumeroJogador2 : ultimoNumeroJogador1) + numeroSelecionado;

            if (valorCelula == esperado) {
                jogadaValida = true;
            } else {
                tocarSom(somErro); // Dispara o erro instantaneamente!
                mostrarMensagem("Jogada inválida", "Soma incorreta! O valor esperado era: " + esperado + "\nVocê perdeu a vez.");
                mudarJogador();
                numeroSelecionado = -1;
                atualizarMarcadores();
                verificarEmpate();
                return;
            }
        }

        if (jogadaValida) {
            // Dispara o som de acerto imediatamente antes de pintar a tela
            tocarSom(somAcerto);

            btn.setEnabled(false);
            btn.setTag(jogadorAtual);
            btn.setBackgroundResource(jogadorAtual == 1 ? R.drawable.bg_btn_jogador1_verde : R.drawable.bg_btn_jogador2_azul);

            if (verificarVitoria()) {
                tocarSom(somVitoria); // Som de vitória ANTES da transição de tela
                mostrarMensagemVitoria(jogadorAtual);
                return;
            }

            mudarJogador();
            numeroSelecionado = -1;
            atualizarMarcadores();
            verificarEmpate();
        }
    }

    private void mudarJogador() {
        jogadorAtual = 3 - jogadorAtual;
        tvInfo.setText("Jogador " + jogadorAtual + ":\nEscolha um\nnúmero no\nmarcador");

        // NOVO: Centralizamos a mudança de cor do painel e visibilidade das imagens aqui
        atualizarElementosVisuais();
    }

    private boolean verificarVitoria() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 2; j++) {
                if (tresIguais(tabuleiro[i][j], tabuleiro[i][j+1], tabuleiro[i][j+2]))
                    return true;
            }
        }
        for(int j = 0; j < 4; j++){
            for(int i = 0; i < 2; i++){
                if(tresIguais(tabuleiro[i][j], tabuleiro[i+1][j], tabuleiro[i+2][j]))
                    return true;
            }
        }
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 2; j++){
                if (tresIguais(tabuleiro[i][j], tabuleiro[i+1][j+1], tabuleiro[i+2][j+2]))
                    return true;
            }
        }
        for(int i = 0; i < 2; i++){
            for(int j = 2; j < 4; j++){
                if (tresIguais(tabuleiro[i][j], tabuleiro[i+1][j-1], tabuleiro[i+2][j-2]))
                    return true;
            }
        }
        return false;
    }

    private boolean tresIguais(Button a, Button b, Button c) {
        Object tagA = a.getTag();
        return tagA != null && tagA.equals(b.getTag()) && tagA.equals(c.getTag());
    }

    private boolean existeJogadaValida(int jogador) {
        int ultimoAdversario = (jogador == 1) ? ultimoNumeroJogador2 : ultimoNumeroJogador1;

        if ((jogador == 1 && primeiraRodadaJogador1) || (jogador == 2 && primeiraRodadaJogador2)) {
            for (int n = 1; n <= 6; n++) {
                if (existeCelulaLivreComValor(n)) return true;
            }
            return false;
        }

        for (int n = 1; n <= 6; n++) {
            int soma = n + ultimoAdversario;
            if (existeCelulaLivreComValor(soma)) return true;
        }
        return false;
    }

    private boolean existeCelulaLivreComValor(int valor) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                Button btn = tabuleiro[i][j];
                if (btn.isEnabled()) {
                    int v = Integer.parseInt(btn.getText().toString());
                    if (v == valor) return true;
                }
            }
        }
        return false;
    }

    private void verificarEmpate() {
        boolean atual = existeJogadaValida(jogadorAtual);
        boolean outro = existeJogadaValida(3 - jogadorAtual);

        if (!atual && !outro) {
            mostrarMensagem("Empate", "Não há mais jogadas possíveis!");
            encerrarJogo();
        }
    }

    private void encerrarJogo() {
        tvInfo.append("\nClique para\nvoltar ao menu");
        tvInfo.setOnClickListener(v -> {
            Intent intent = new Intent(Tabuleiro.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                tabuleiro[i][j].setEnabled(false);
            }
        }
    }

    private void mostrarDialogoCancelarPartida() {
        new AlertDialog.Builder(this)
                .setTitle("Cancelar Partida?")
                .setMessage("Tem certeza que deseja voltar ao menu inicial? O jogo atual será cancelado e o progresso perdido.")
                .setPositiveButton("Sim, sair", (dialog, which) -> {
                    // Limpa a memória e volta para a tela inicial matando o Tabuleiro
                    Intent intent = new Intent(Tabuleiro.this, MainActivity.class);
                    // A flag CLEAR_TOP garante que a MainActivity não seja duplicada na memória
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                    finish(); // Destrói a partida atual
                })
                .setNegativeButton("Continuar jogando", null) // Não faz nada, apenas fecha o diálogo
                .show();
    }

    private void mostrarMensagem(String titulo, String mensagem) {
        new AlertDialog.Builder(this)
                .setTitle(titulo)
                .setMessage(mensagem)
                .setPositiveButton("OK", null)
                .show();
    }

    private void mostrarMensagemVitoria(int jogador) {
        // Cria a intenção de ir para a tela de Fim de Jogo
        Intent intent = new Intent(Tabuleiro.this, FimDeJogoActivity.class);

        // Pendura uma variável chamada "VENCEDOR" na Intent para a próxima tela ler
        intent.putExtra("VENCEDOR", jogador);

        startActivity(intent);
        finish(); // Encerra a tela do tabuleiro para o jogador não voltar para o jogo ganho
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (soundPool != null) {
            soundPool.release();
            soundPool = null;
        }
    }
}