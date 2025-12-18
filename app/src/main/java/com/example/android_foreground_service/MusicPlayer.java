package com.example.android_foreground_service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import java.io.IOException;

public class MusicPlayer extends Service {
    MediaPlayer mediaPlayer;


    @Override
    public void onCreate() {
        super.onCreate();
        startForeground(1, createNotification());
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String url = intent.getStringExtra("url");
        startPlayer(url);

        return START_STICKY;
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    private Notification createNotification(){
        NotificationChannel channel = new NotificationChannel("music_channel", "Music Playback", NotificationManager.IMPORTANCE_LOW);
        getSystemService(NotificationManager.class).createNotificationChannel(channel);
        return new NotificationCompat.Builder(this, "music_channel")
                .setContentTitle("Music Playing")
                .setContentText("Music is playing now. tap to stop")
                .setSmallIcon(R.drawable.ic_launcher_background)
                .setOngoing(true)
                .build();

    }
    private void startPlayer(String url){
        stopPlayer();
        mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mediaPlayer.setDataSource(url);

            mediaPlayer.setOnPreparedListener(MediaPlayer::start);

            mediaPlayer.setOnErrorListener((mp, what, extra) -> {
                stopPlayer();
                return true;
            });

            mediaPlayer.prepareAsync();

        } catch (IOException ignored) {

        }

    }
    private void stopPlayer() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopPlayer();
        stopForeground(true);
        stopSelf();
    }
}
