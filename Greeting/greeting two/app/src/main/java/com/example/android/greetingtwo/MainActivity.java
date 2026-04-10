package com.example.android.greetingtwo;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.android.greetingtwo.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

TextView lblfullname,lblresult;
EditText txtfullname;
Button btnbutton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        lblfullname=(TextView) findViewById(R.id.lblfullname);
        lblresult=(TextView) findViewById(R.id.lblresult);
        txtfullname=(EditText)findViewById(R.id.txtfullname);
        btnbutton=(Button)findViewById(R.id.btnbutton);}
    public void sayHi(android.view.View parameter){
            String fullName  = txtfullname.getText().toString();
            String greeting = "Hi " + fullName;
            lblresult.setText(greeting);
            }
     }