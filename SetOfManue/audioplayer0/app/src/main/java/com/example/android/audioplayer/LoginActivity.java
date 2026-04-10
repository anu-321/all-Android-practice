package com.example.android.audioplayer;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.android.audioplayer.databinding.ActivityLoginBinding;
import com.example.android.audioplayer.ui.login.LoginViewModel;

public class LoginActivity extends Activity {
    TextView lblUserName, lblPassword;
    EditText txtUserName, txtPassword;
    CheckBox chkRemember;
    Button btnLogIn;
    private LoginViewModel loginViewModel;
    private ActivityLoginBinding binding;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login1);
        lblUserName = (TextView) findViewById(R.id.lblUserName);
        lblPassword = (TextView) findViewById(R.id.lblPassword);
        txtUserName = (EditText) findViewById(R.id.txtUserName);
        txtPassword = (EditText) findViewById(R.id.txtPassword);
        chkRemember = (CheckBox) findViewById(R.id.chkRemember);
        btnLogIn = (Button) findViewById(R.id.btnLogIn);
        btnLogIn.setOnClickListener((View.OnClickListener) this);
        SharedPreferences prefs = this.getSharedPreferences("loginSetting", Activity.MODE_PRIVATE);
        String username = prefs.getString("username", "");
        String password = prefs.getString("password", "");
        txtUserName.setText(username);
        txtPassword.setText(password);

    }


    public void onClick(View button) {
        if (chkRemember.isChecked()) { SharedPreferences prefs = this.getSharedPreferences("loginSetting", Activity.MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("username", txtUserName.getText().toString());
            editor.putString("password", txtPassword.getText().toString());
            editor.commit();
            Toast.makeText(this, "Remember Me", Toast.LENGTH_SHORT).show();
        } else { Toast.makeText(this, "Dont Remember Me", Toast.LENGTH_SHORT).show();
        }
    }
}
