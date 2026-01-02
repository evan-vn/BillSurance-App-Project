package com.evanthai.insuranceappversion1;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.evanthai.insuranceappversion1.models.ModelPatient;
import com.evanthai.insuranceappversion1.submenu.securityInfo.PasswordActivity;
import com.evanthai.insuranceappversion1.submenu.securityInfo.UserIDActivity;

public class SecurityActivity extends AppCompatActivity {

    Button btnUerID;
    Button btnPassword;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_security);
        btnUerID = findViewById(R.id.btnUserId);
        btnPassword =findViewById(R.id.btnPasswod);



        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();

        // Customize the back button
        actionBar.setHomeAsUpIndicator(R.drawable.ic_back);

        // showing the back button in action bar
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setTitle("Change User ID");




    }

    public void btnUserIDClick(View view){
        int id;
        id = getIntent().getIntExtra("paID", -1);
        if(id != -1){
            Intent intent = new Intent(SecurityActivity.this, UserIDActivity.class);
            intent.putExtra("paID", id);
            startActivity(intent);
        }else{
            Toast.makeText(SecurityActivity.this, "Can not access user ID", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(SecurityActivity.this, MainActivity.class));

        }

    }
    public void btnPasswordClick(View view){

        int id;
        id = getIntent().getIntExtra("paID", -1);
        if(id != -1){
            Intent intent = new Intent(SecurityActivity.this, PasswordActivity.class);
            intent.putExtra("paID", id);
            startActivity(intent);
        }else{
            Toast.makeText(SecurityActivity.this, "Can not access password", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(SecurityActivity.this, MainActivity.class));

        }
    }


    //Get back to previous page
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()){
            case android.R.id.home:
                this.finish();
                return true;
        }

        return super.onOptionsItemSelected(item);
    }
}