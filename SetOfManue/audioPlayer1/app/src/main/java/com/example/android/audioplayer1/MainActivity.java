package com.example.android.audioplayer1;

import android.content.Intent;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.preference.PreferenceActivity;
import android.provider.ContactsContract;
import android.view.View;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.android.audioplayer1.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
Button btnPlaySound,btnPreference,btnPlayVideo,btnLoadImage,btnReadTextFile,;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
setContentView(R.layout.activity_main);
btnPlaySound=(Button) findViewById(R.id.btnPlaySound);
btnPreference=(Button)findViewById(R.id.btnPreference);
btnPlayVideo=(Button)findViewById(R.id.btnPlayVideo);
btnLoadImage=(Button)findViewById(R.id.btnLoadImage);
btnReadTextFile=(Button)findViewById(R.id.btnReadTextFile);

        btnLoadImage.setOnClickListener(this);
        btnPlayVideo.setOnClickListener(this);
        btnPlaySound.setOnClickListener(this);
        btnPreference.setOnClickListener(this);
        btnReadTextFile.setOnClickListener(this);


}

    @Override
    public void onClick(View button) { if(button.getId()==btnPlaySound.getId()) {
        MediaPlayer mp = MediaPlayer.create(this, R.raw.soundsgood);
        mp.start();
        }
else if(button.getId()==btnPreference.getId()) {

        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);

    }
    else if(button.getId()==btnLoadImage.getId()) {

        Intent intent = new Intent(this, LoadImageActivity.class);
        startActivity(intent);

    }
    else if(button.getId()==btnPlayVideo.getId()) {

        Intent intent = new Intent(this, PlayVideoActivity.class);
        startActivity(intent);

    }
    else if(button.getId()==btnReadTextFile.getId()) {

        Intent intent = new Intent(this, RaedTextFileActivity .class);
        startActivity(intent);

    }

    }}
