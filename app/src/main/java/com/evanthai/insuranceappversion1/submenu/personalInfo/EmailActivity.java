package com.evanthai.insuranceappversion1.submenu;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.evanthai.insuranceappversion1.MainActivity;
import com.evanthai.insuranceappversion1.R;
import com.evanthai.insuranceappversion1.common.RegularFunctions;
import com.evanthai.insuranceappversion1.connection.ConnectionHelper;
import com.evanthai.insuranceappversion1.models.ModelPatient;

import java.sql.SQLException;

public class EmailActivity extends AppCompatActivity {
    ModelPatient patient;
    EditText edEmail;
    Button btnChangeEmail, btnSaveEmail;
    RegularFunctions regularFunctions;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_email);
        //Display toolbar and settings
        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();

        // Customize the back button
        actionBar.setHomeAsUpIndicator(R.drawable.ic_back);
        // showing the back button in action bar
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setTitle("Email Address");
        //Declare
        edEmail = findViewById(R.id.edEmail);
        btnChangeEmail = findViewById(R.id.btnChangeEmail);
        btnSaveEmail = findViewById(R.id.btnSaveEmail);

        //Get patient info
        patient = (ModelPatient) getIntent().getSerializableExtra("paInfo");
        String original_email = patient.getEmail();
        edEmail.setText(original_email);

        btnChangeEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Set edit text and save button enable true
                edEmail.setEnabled(true);
                btnSaveEmail.setEnabled(true);
                btnChangeEmail.setEnabled(false);

            }
        });

        btnSaveEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //check empty
                if (edEmail.getText().toString().trim().equals("")) {
                    Toast.makeText(EmailActivity.this, "Please enter your new email!", Toast.LENGTH_SHORT).show();
                } else {
                    //Confirm new email
                    String new_email = edEmail.getText().toString().trim();
                    if (regularFunctions.isValiatedEmail(new_email)) {
                        String message = "New email: " + new_email;
                        //Popup panel
                        AlertDialog.Builder builder = new AlertDialog.Builder(EmailActivity.this);
                        builder.setMessage(message)
                                .setTitle(R.string.confirm_dialog_title)

                                .setPositiveButton(R.string.confirm, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        // CONFIRM

                                        //Update database
                                        ConnectionHelper helper = new ConnectionHelper();
                                        try {
                                            //check Update
                                            //String new_email = edEmail.getText().toString().trim();
                                            helper.UpdateEmailAddress(new_email, patient.getId());
                                            //Log.d("TAG", "I am here!");
                                            Toast.makeText(EmailActivity.this, "New email is updated successfully", Toast.LENGTH_SHORT).show();
                                            edEmail.setEnabled(false);
                                            btnSaveEmail.setEnabled(false);
                                            btnChangeEmail.setEnabled(true);
                                            startActivity(new Intent(EmailActivity.this, MainActivity.class));
                                        } catch (SQLException throwables) {
                                            throwables.printStackTrace();
                                            Toast.makeText(EmailActivity.this, "Updating address was failed", Toast.LENGTH_SHORT).show();
                                            btnChangeEmail.setEnabled(true);
                                            edEmail.setEnabled(false);
                                            btnSaveEmail.setEnabled(false);

                                        }


                                    }
                                })
                                .setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        // CANCEL
                                        //Get original email
                                        edEmail.setText(original_email);
                                        btnChangeEmail.setEnabled(true);
                                        edEmail.setEnabled(false);
                                        btnSaveEmail.setEnabled(false);

                                    }
                                });
                        // Create the AlertDialog object and return it
                        builder.create().show();

                    }else{
                        Toast.makeText(EmailActivity.this, "Your email address is not valiated", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });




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