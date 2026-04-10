package com.example.android.audioplayer1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

public class SplashActivity extends Activity {

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
final Context context = this;
Thread timerThread = new Thread()
{public void run(){
    try
{sleep(5000);

}
catch (InterruptedException e) {
   e.printStackTrace();
    }
finally
{Intent intent = new Intent(SplashActivity.this, MainActivity.class);
startActivity(intent);
}
}

};
timerThread.start();
}}
