package com.example.android.audioplayer1;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class LoginActivity extends Activity implements View.OnClickListener {
    TextView lblUserName,lblPassword;
    EditText txtUserName,txtPassword;
    Button btnLogin;
    CheckBox chkRemember;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log);
        lblUserName=(TextView)findViewById(R.id.lblUserName);
        lblPassword=(TextView)findViewById(R.id.lblPassword);
        txtUserName=(EditText)findViewById(R.id.txtUserName);
        txtPassword=(EditText)findViewById(R.id.txtPassword);
        btnLogin=(Button)findViewById(R.id.btnLogin);
        chkRemember=(CheckBox)findViewById(R.id.chkRemember);
        btnLogin.setOnClickListener(this);
        chkRemember.setOnClickListener(this);
        SharedPreferences sp=this.getSharedPreferences("login",MODE_PRIVATE);
        String username=sp.getString("username","");
        String password=sp.getString("password","");
        txtUserName.setText(username);
        txtPassword.setText(password);

    }

    @Override
    public void onClick(View v) {if(chkRemember.isChecked()) {
        SharedPreferences sp=this.getSharedPreferences("login",MODE_PRIVATE);
        SharedPreferences.Editor editor=sp.edit();
        editor.putString("username",txtUserName.getText().toString());
        editor.putString("password",txtPassword.getText().toString());
        editor.commit();
        Toast.makeText(this, "Data Saved", Toast.LENGTH_SHORT).show();
    } else { Toast.makeText(this, "Data Not Saved", Toast.LENGTH_SHORT).show();
        }
    }
}
