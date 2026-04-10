package com.example.android.audioplayer;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;

import com.example.android.audioplayer.ui.login.LoginActivity;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import android.widget.Button;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    Button btnPlaySound, btnPreference;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnPlaySound = (Button) findViewById(R.id.btnPlaySound);
        btnPreference = (Button) findViewById(R.id.btnPreference);
        btnPreference.setOnClickListener((View.OnClickListener) this);
        btnPlaySound.setOnClickListener((View.OnClickListener) this);
    }

    public void onClick(View button) {
        if (button.getId() == btnPlaySound.getId()) {
            MediaPlayer mp = MediaPlayer.create(this, R.raw.clapping_sound);
            mp.start();
        } else if (button.getId() == btnPreference.getId()) {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);

    }
}}
