package com.example.android_foreground_service;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.android_foreground_service.databinding.ActivityMainBinding;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        checkNotificationPermission();
        handleClickListeners();

    }





    private void handleClickListeners(){
        binding.btnStart.setOnClickListener(v -> {
            String url = binding.edText.getText().toString().trim();

            if (url.isEmpty()) {
                Toast.makeText(this, "Enter valid URL", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, MusicPlayer.class);
            intent.putExtra("url",url);
            ContextCompat.startForegroundService(this, intent);
        });

        binding.btnStop.setOnClickListener(v->{
            Intent intent = new Intent(this, MusicPlayer.class);
            stopService(intent); //this calls onDestroy on MusicPlayer.java
        });



    }


    private void checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Android 13+
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                openAppNotificationSettings();
            }
        }
    }

    private void openAppNotificationSettings(){
        Intent intent = new Intent();
        intent.setAction(Settings.ACTION_APP_NOTIFICATION_SETTINGS);

        intent.putExtra(Settings.EXTRA_APP_PACKAGE, getPackageName());

        startActivity(intent);
    }



    @Override
    protected void onDestroy() {
        super.onDestroy();



    }

}
