package com.example.android.audioplayer1;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.example.android.audioplayer1.R;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class RaedTextFileActivity extends Activity implements View.OnClickListener {

    EditText txtFileContent;
    Button btnReadFromFile;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_read_text_file);

        btnReadFromFile = findViewById(R.id.btnReadFromFile);
        txtFileContent = findViewById(R.id.txtFileContent);

        btnReadFromFile.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {

        BufferedReader reader = null;
        StringBuilder stringBuilder = new StringBuilder();

        try {
            reader = new BufferedReader(
                    new InputStreamReader(getAssets().open("androida.txt"), "UTF-8"));

            String mLine;
            while ((mLine = reader.readLine()) != null) {
                stringBuilder.append(mLine).append("\n");
            }

            txtFileContent.setText(stringBuilder.toString());

        } catch (Exception e) {
            txtFileContent.setText("Error reading file");
        } finally {
            try {
                if (reader != null) reader.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

