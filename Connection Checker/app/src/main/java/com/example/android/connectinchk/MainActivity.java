package com.example.android.connectinchk;

import android.Manifest;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;


import androidx.annotation.RequiresPermission;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.android.connectinchk.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
Button btn_check_connection;
Button btn_check_data;
    private boolean connectivity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btn_check_connection=(Button)findViewById(R.id.btn_check_connection);
        btn_check_data=(Button)findViewById(R.id.btn_check_data);
        btn_check_connection.setOnClickListener(this);
        btn_check_data.setOnClickListener(this);
}

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    @Override
    public void onClick(View button) {

        if (button.getId() == R.id.btn_check_connection) {

            ConnectivityManager cm =
                    (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);

            if (cm != null) {
                Network network = cm.getActiveNetwork();

                if (network != null) {
                    NetworkCapabilities capabilities = cm.getNetworkCapabilities(network);

                    if (capabilities != null &&
                            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) {

                        Toast.makeText(this, "WiFi connected", Toast.LENGTH_SHORT).show();

                    } else {
                        Toast.makeText(this, "WiFi not connected", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    Toast.makeText(this, "No internet connection", Toast.LENGTH_SHORT).show();
                }
            }}}}