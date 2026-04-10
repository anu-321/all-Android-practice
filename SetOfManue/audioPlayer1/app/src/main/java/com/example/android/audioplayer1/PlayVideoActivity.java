package com.example.android.audioplayer1;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.VideoView;

public class PlayVideoActivity extends Activity implements View.OnClickListener {
    Button btnPlayVideo;
    VideoView videoViewTraining;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_play);
btnPlayVideo=(Button)findViewById(R.id.btnPlayVideo);
videoViewTraining=(VideoView)findViewById(R.id.videoViewTraining);
        btnPlayVideo.setOnClickListener(this);
          }

    @Override
    public void onClick(View v) {VideoView videoViewTraining = (VideoView) findViewById(R.id.videoViewTraining);
Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.cat);
videoViewTraining.setVideoURI(uri);

videoViewTraining.start();


    }
}