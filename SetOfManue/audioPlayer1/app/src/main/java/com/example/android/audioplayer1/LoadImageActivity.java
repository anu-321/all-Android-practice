package com.example.android.audioplayer1;

import android.app.Activity;
import android.content.res.AssetManager;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import java.io.IOException;
import java.io.InputStream;

public class LoadImageActivity extends Activity implements View.OnClickListener {
    Button btnLoadImage;
    ImageView imgvw;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_load);
       btnLoadImage = (Button) findViewById(R.id.btnLoadImage);
       imgvw = (ImageView) findViewById(R.id.imgvw);
        btnLoadImage.setOnClickListener(this);
    }

    private void loadImages(String fileName, ImageView imageView)  {
        AssetManager assetsManager = getAssets();
        try {
            InputStream image=assetsManager.open(fileName);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);

            imageView.setImageBitmap(BitmapFactory.decodeStream(image));
        } catch (IOException e) {
            e.printStackTrace();
        }


    }

    public void onClick(View v) {
        loadImages("anisa.jpg", imgvw);


    }
}



