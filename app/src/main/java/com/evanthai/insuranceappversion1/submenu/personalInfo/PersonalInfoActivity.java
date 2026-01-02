package com.evanthai.insuranceappversion1.submenu;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.evanthai.insuranceappversion1.R;
import com.evanthai.insuranceappversion1.menu.ProfileActivity;
import com.evanthai.insuranceappversion1.models.ModelPatient;

public class PersonalInfoActivity extends AppCompatActivity {
    ModelPatient patient;
    TextView patient_name;
    Button btnMailing, btnEmail, btnPhoneNum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_info);
        patient_name = findViewById(R.id.patient_name);
        btnMailing = findViewById(R.id.btnMaillingAddress);
        btnEmail = findViewById(R.id.btnEmail);
        btnPhoneNum = findViewById(R.id.btnPhoneNumber);
        //set Toolbar
        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();

        // Customize the back button
        actionBar.setHomeAsUpIndicator(R.drawable.ic_back);

        // showing the back button in action bar
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setTitle("Personal Information");
        //Get extra
        patient = (ModelPatient) getIntent().getSerializableExtra("paInfo");
        String name = patient.getFirst_name()+ " " + patient.getLast_name();
        patient_name.setText(name);




        btnMailing.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (patient != null) {
                        Intent intent = new Intent(PersonalInfoActivity.this, MaillingActivity.class);
                        intent.putExtra("paInfo", patient);
                        startActivity(intent);

                    } else {
                        Log.d("TAG", "None");
                    }
                }
            });

        btnEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (patient != null) {
                    Intent intent = new Intent(PersonalInfoActivity.this, EmailActivity.class);
                    intent.putExtra("paInfo", patient);
                    startActivity(intent);

                } else {
                    Log.d("TAG", "None");
                }
            }
        });

        btnPhoneNum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (patient != null) {
                    Intent intent = new Intent(PersonalInfoActivity.this, PhoneActivity.class);
                    intent.putExtra("paInfo", patient);
                    startActivity(intent);

                } else {
                    Log.d("TAG", "None");
                }
            }
        });




    }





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