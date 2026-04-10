package com.example.android.simplecalcu;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
EditText txtFv,txtSv;
TextView lblResult;
Button btnButton1,btnButton2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        txtFv = (EditText)findViewById(R.id.txtFv);
        txtSv = (EditText)findViewById(R.id.txtSv);
        lblResult = (TextView)findViewById(R.id.lblResult);
        btnButton1= (Button)findViewById(R.id.btnButton1);
        btnButton2= (Button)findViewById(R.id.btnButton2);
    }
    public void add(android.view.View parameter){
      int fv=Integer.parseInt(txtFv.getText().toString());
      int sv=Integer.parseInt(txtSv.getText().toString());
      int result=fv+sv;
      lblResult.setText(String.valueOf(result));

    }
    public void sub(android.view.View parameter){
        int fv=Integer.parseInt(txtFv.getText().toString());
        int sv=Integer.parseInt(txtSv.getText().toString());
        int result=fv-sv;
        lblResult.setText(String.valueOf(result));
    }
}