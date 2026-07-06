package com.example.velhadaadicao;

import android.app.Activity;
import android.app.Application;
import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class JogoApplication extends Application implements Application.ActivityLifecycleCallbacks {

    private MediaPlayer mediaPlayer;
    private int activityReferences = 0;
    private boolean isActivityChangingConfigurations = false;

    @Override
    public void onCreate() {
        super.onCreate();
        // Registra esta classe para "escutar" o abrir e fechar de todas as telas do app
        registerActivityLifecycleCallbacks(this);

        // Inicializa o MediaPlayer com a sua trilha sonora
        mediaPlayer = MediaPlayer.create(this, R.raw.victory_lap_gemini);

        if (mediaPlayer != null) {
            // Faz a música tocar em loop infinito
            mediaPlayer.setLooping(true);

            // Dica de Sênior: Abaixe o volume da trilha (ex: 30%)
            // para que ela não abafe os efeitos sonoros de clique e vitória.
            mediaPlayer.setVolume(0.3f, 0.3f);
        }
    }

    @Override
    public void onActivityStarted(@NonNull Activity activity) {
        if (++activityReferences == 1 && !isActivityChangingConfigurations) {
            // O aplicativo acabou de ser aberto ou trazido para o primeiro plano
            if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                mediaPlayer.start();
            }
        }
    }

    @Override
    public void onActivityStopped(@NonNull Activity activity) {
        isActivityChangingConfigurations = activity.isChangingConfigurations();
        if (--activityReferences == 0 && !isActivityChangingConfigurations) {
            // O aplicativo foi fechado ou minimizado (background)
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        }
    }

    // --- Métodos obrigatórios da interface que não precisamos alterar ---
    @Override public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {}
    @Override public void onActivityResumed(@NonNull Activity activity) {}
    @Override public void onActivityPaused(@NonNull Activity activity) {}
    @Override public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {}
    @Override public void onActivityDestroyed(@NonNull Activity activity) {}
}