package com.evanthai.insuranceappversion1.submenu;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Context;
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

public class PhoneActivity extends AppCompatActivity {
    ModelPatient patient;
    EditText edPhoneNumber;
    Button btnChangePhone, btnSavePhone;
    RegularFunctions regularFunctions;
    Context context;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phone);
        //Display toolbar and settings
        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();

        // Customize the back button
        actionBar.setHomeAsUpIndicator(R.drawable.ic_back);
        // showing the back button in action bar
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setTitle("Phone Number");
        //Declare
        edPhoneNumber = findViewById(R.id.edPhone);
        btnChangePhone = findViewById(R.id.btnChangePhoneNum);
        btnSavePhone = findViewById(R.id.btnSavePhoneNum);

        //Get patient info
        patient = (ModelPatient) getIntent().getSerializableExtra("paInfo");
        String original_phone = patient.getPhone_number();
        String new_format = regularFunctions.formatPhoneNumber(original_phone);
        edPhoneNumber.setText(new_format);

        btnChangePhone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Set edit text and save button enable true
                edPhoneNumber.setEnabled(true);
                edPhoneNumber.setText("");
                btnSavePhone.setEnabled(true);
                btnChangePhone.setEnabled(false);

            }
        });
        //Save new phone number
        btnSavePhone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //check empty
                if (edPhoneNumber.getText().toString().trim().equals("")) {
                    Toast.makeText(PhoneActivity.this, "Please enter your new phone number!", Toast.LENGTH_SHORT).show();
                } else {
                    //Confirm new phone number , should be formatted (336)-775-6789
                    String new_phone = edPhoneNumber.getText().toString().trim();
                    String check_phone = regularFunctions.formatPhoneNumber(new_phone);
                    if(check_phone != null){
                    String message = "New phone number: " + check_phone;
                    //Popup panel
                    AlertDialog.Builder builder = new AlertDialog.Builder(PhoneActivity.this);
                    builder.setMessage(message)
                            .setTitle(R.string.confirm_dialog_title)

                            .setPositiveButton(R.string.confirm, new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    // CONFIRM

                                    //Update database
                                    ConnectionHelper helper = new ConnectionHelper();
                                    try {
                                        //check Update

                                        helper.UpdatePhoneNumber(new_phone, patient.getId());

                                        Toast.makeText(PhoneActivity.this, "New phone number is updated successfully", Toast.LENGTH_SHORT).show();
                                        edPhoneNumber.setEnabled(false);
                                        btnSavePhone.setEnabled(false);
                                        btnChangePhone.setEnabled(true);
                                        startActivity(new Intent(PhoneActivity.this, MainActivity.class));
                                    } catch (SQLException throwables) {
                                        throwables.printStackTrace();
                                        Toast.makeText(PhoneActivity.this, "Updating phone number was failed", Toast.LENGTH_SHORT).show();
                                        btnChangePhone.setEnabled(true);
                                        edPhoneNumber.setEnabled(false);
                                        btnSavePhone.setEnabled(false);
                                    }


                                }
                            })
                            .setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    // CANCEL
                                    edPhoneNumber.setText(new_format);
                                    edPhoneNumber.setEnabled(false);
                                    btnSavePhone.setEnabled(false);
                                    btnChangePhone.setEnabled(true);

                                }
                            });
                    // Create the AlertDialog object and return it
                    builder.create().show();
//check phone
                }else{
                        Toast.makeText(PhoneActivity.this, "Please check your phone number again.", Toast.LENGTH_SHORT).show();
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