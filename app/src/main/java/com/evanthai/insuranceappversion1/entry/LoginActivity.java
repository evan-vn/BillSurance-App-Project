package com.evanthai.insuranceappversion1.entry;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.evanthai.insuranceappversion1.MainActivity;
import com.evanthai.insuranceappversion1.R;
import com.evanthai.insuranceappversion1.common.CheckInternetActivity;
import com.evanthai.insuranceappversion1.common.Util;

public class LoginActivity extends AppCompatActivity {
    Button btnLogin;
    TextView tvResetPassword, tvSignUp;
    EditText txtUserNameLogin, txtPasswordLogin;
    //View progress bar here
    View progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        btnLogin = findViewById(R.id.btnLogin);
        txtUserNameLogin = findViewById(R.id.txtUsernameLogin);
        txtPasswordLogin = findViewById(R.id.txtPasswordLogin);
        tvResetPassword = findViewById(R.id.ResetPasswordLogin);
        tvSignUp = findViewById(R.id.tvSignUp);

        progressBar = findViewById(R.id.progressBar);



        //reset password clicked
        tvResetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(LoginActivity.this, "Reset Password Clicked!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(LoginActivity.this, ResetPasswordActivity.class));
            }
        });
        //Signup text clicked
        tvSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
                startActivity(intent);
            }
        });

    }

    public void btnLoginClick(View v){

        //Check connection
        if(Util.connectionAvailable(this)){
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);
        }else{
            startActivity(new Intent(LoginActivity.this, CheckInternetActivity.class));
        }

    }


}