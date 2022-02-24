package com.evanthai.insuranceappversion1.entry;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.evanthai.insuranceappversion1.R;
import com.google.android.material.textfield.TextInputEditText;

public class ResetPasswordActivity extends AppCompatActivity {
    TextInputEditText txtEmail;
    TextView tvMessage;
    LinearLayout llResetPass, llMessage;
    Button btnRetry;
    View progressBar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        txtEmail = findViewById(R.id.txtEmail);
        tvMessage = findViewById(R.id.txtMessage);
        llMessage = findViewById(R.id.llMessage);
        llResetPass = findViewById(R.id.llReset);
        btnRetry = findViewById(R.id.btnRetry);
        progressBar = findViewById(R.id.progressBar);

    }
    public void btnResetPassClick(View v){
        String email = txtEmail.getText().toString().trim();
        if(email.equals("")){
            txtEmail.setError("Please Enter Email");
        }else{
            Toast.makeText(this, "Change password successfully", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(ResetPasswordActivity.this, LoginActivity.class));



        }
    }




}