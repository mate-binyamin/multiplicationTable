package com.example.multiplicationtable;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    EditText etFstName;
    EditText etLstName;
    Button btnIntent;
    SharedPreferences sharedPrefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etFstName = findViewById(R.id.etFstName);
        etLstName = findViewById(R.id.etLstName);
        btnIntent = findViewById(R.id.btnIntent);
        sharedPrefs = getSharedPreferences("myPrefs", Context.MODE_PRIVATE);
        if(sharedPrefs.contains("first name")) {
            etFstName.setText(sharedPrefs.getString("first name", ""));
        }

        if(sharedPrefs.contains("last name")) {
            etLstName.setText(sharedPrefs.getString("last name", ""));
        }
    }


    public void checkClicked(View view){
        String firstName = etFstName.getText().toString();
        String lastName = etLstName.getText().toString();
        sharedPrefs.edit().putString("first name", firstName).apply();
        sharedPrefs.edit().putString("last name", lastName).apply();
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("first name", firstName);
        intent.putExtra("last name", lastName);
        startActivity(intent);
    }



}