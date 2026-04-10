package com.example.android.greeting;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.android.greeting.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    TextView lblFullName, lblResult;
    EditText txtFullName;
    Button btnSayHello;
    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot()); //

        lblFullName = (TextView) findViewById(R.id.lblFullName);
        txtFullName = (EditText) findViewById(R.id.txtFullName);
        btnSayHello = (Button) findViewById(R.id.btnSayHello);
        lblResult = (TextView) findViewById(R.id.lblResult);
    }
    public void sayHello(View parameter){
    String fullName = txtFullName.getText().toString();
    String Greeting = "Hello " + fullName;
    lblResult.setText(Greeting);


    }
}