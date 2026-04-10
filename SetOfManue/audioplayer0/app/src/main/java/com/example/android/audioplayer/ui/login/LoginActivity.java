package com.example.android.audioplayer.ui.login;

import android.app.Activity;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.android.audioplayer.R;
import com.example.android.audioplayer.ui.login.LoginViewModel;
import com.example.android.audioplayer.ui.login.LoginViewModelFactory;
import com.example.android.audioplayer.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {
    TextView lblUserName, lblPassword;
    EditText txtUserName, txtPassword;
    CheckBox chkRemember;
    Button btnLogIn;
    private LoginViewModel loginViewModel;
    private ActivityLoginBinding binding;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layoutlogin);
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