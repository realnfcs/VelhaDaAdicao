package com.example.velhadaadicao.Tools;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import java.util.Random;

public class BackgroundAnimationManager {

    private final int screenWidth;
    private final int screenHeight;
    private final Random random = new Random();

    // Construtor: Recebe a Activity apenas para calcular o tamanho da tela uma única vez
    public BackgroundAnimationManager(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.screenWidth = displayMetrics.widthPixels;
        this.screenHeight = displayMetrics.heightPixels;
    }

    // Método público: Usa "varargs" (...) para aceitar quantas imagens você quiser passar
    public void startAnimation(ImageView... shapes) {
        for (ImageView shape : shapes) {
            // O .post() garante que a imagem foi desenhada antes de animar
            shape.post(() -> animateView(shape));
        }
    }

    // O método privado com a lógica otimizada (encapsulado, ninguém de fora acessa)
    private void animateView(final ImageView shape) {
        // Aceleração de Hardware para não travar
        shape.setLayerType(View.LAYER_TYPE_HARDWARE, null);

        // Sorteia a posição e o tempo
        int maxX = Math.max(1, screenWidth - shape.getWidth());
        shape.setX(random.nextInt(maxX));
        long duracaoQueda = 4000 + random.nextInt(4000);

        // Prepara o objeto no ponto de partida (topo da tela)
        shape.setY(-shape.getHeight());
        shape.setRotation(0f);
        float rotacaoAleatoria = 360f * (random.nextBoolean() ? 1 : -1);

        // Executa a animação
        shape.animate()
                .y(screenHeight)
                .rotationBy(rotacaoAleatoria)
                .setDuration(duracaoQueda)
                .setInterpolator(new LinearInterpolator())
                .withEndAction(() -> {
                    // Loop infinito
                    animateView(shape);
                })
                .start();
    }
}
