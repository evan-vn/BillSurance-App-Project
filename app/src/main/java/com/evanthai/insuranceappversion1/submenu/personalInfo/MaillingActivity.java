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
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.evanthai.insuranceappversion1.MainActivity;
import com.evanthai.insuranceappversion1.R;

import com.evanthai.insuranceappversion1.common.RegularFunctions;
import com.evanthai.insuranceappversion1.connection.ConnectionHelper;
import com.evanthai.insuranceappversion1.models.ModelPatient;

import java.sql.SQLException;

public class MaillingActivity extends AppCompatActivity   {
    ModelPatient patient;
    EditText edAddress, edCity, edState, edZipCode;
    Button btnChangeAddress, btnSaveNewAddress;
    Spinner spStates;
    RegularFunctions regularFunctions;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mailling);

        edAddress = findViewById(R.id.edAddress);
        edCity = findViewById(R.id.edCity);
        edState = findViewById(R.id.edState);
        edZipCode = findViewById(R.id.edZip);
        btnChangeAddress = findViewById(R.id.btnChangeAddress);
        btnSaveNewAddress = findViewById(R.id.btnSaveAddress);
        spStates = findViewById(R.id.statesSpiner);

        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();

        // Customize the back button
        actionBar.setHomeAsUpIndicator(R.drawable.ic_back);

        // showing the back button in action bar
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setTitle("Mailling Address");

        patient = (ModelPatient) getIntent().getSerializableExtra("paInfo");
        String address = patient.getAddress();
        String city = patient.getCity();
        String state = patient.getState();
        String zip = patient.getZip_code();
//Set address to each field
        edAddress.setText(address);
        edCity.setText(city);
        edState.setText(state);
        edZipCode.setText(zip);

        //Display spiner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.states, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStates.setAdapter(adapter);
        //set item selected
        spStates.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                String state = adapterView.getItemAtPosition(i).toString().trim();
                if(spStates.getVisibility() == View.VISIBLE &&  !state.equals("--States--")) {
                    edState.setText(state);
                    Toast.makeText(MaillingActivity.this, "State: " + state, Toast.LENGTH_SHORT).show();
                }else if(spStates.getVisibility() == View.VISIBLE &&  state.equals("--States--")){
                    Toast.makeText(MaillingActivity.this, "Please choose your state.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

                btnChangeAddress.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        //disable change button
                        btnChangeAddress.setEnabled(false);
                        //set fields enable true.
                        edAddress.setEnabled(true);
                        edCity.setEnabled(true);
                       // edState.setEnabled(true);
                        edZipCode.setEnabled(true);
                        btnSaveNewAddress.setEnabled(true);
                        spStates.setVisibility(View.VISIBLE);
                    }
                });
        //Save button make sure all fields filled and do function to update infomation in database.
        btnSaveNewAddress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //check all fields
                if(edAddress.getText().toString().trim().equals("")){
                    Toast.makeText(MaillingActivity.this, "Please fill your address!", Toast.LENGTH_SHORT).show();
                }else{
                    if(edCity.getText().toString().trim().equals("")){
                        Toast.makeText(MaillingActivity.this, "Please fill your city!", Toast.LENGTH_SHORT).show();
                    }else{
                        if(edState.getText().toString().trim().equals("")){
                            Toast.makeText(MaillingActivity.this, "Please fill your state!", Toast.LENGTH_SHORT).show();
                        }else{
                            if(edZipCode.getText().toString().trim().equals("") ){

                                Toast.makeText(MaillingActivity.this, "Please fill your zip code!", Toast.LENGTH_SHORT).show();

                            }
                            else{
                                if(!regularFunctions.isValid(edZipCode.getText().toString().trim(), 5)){
                                    Toast.makeText(MaillingActivity.this, "Zip code must be 5 digits", Toast.LENGTH_SHORT).show();
                                }else{
                                //Get all fields and update
                                String new_address = edAddress.getText().toString().trim();
                                String new_city = edCity.getText().toString().trim();
                                String new_state = edState.getText().toString().trim();
                                String new_zip = edZipCode.getText().toString().trim();
                                String message = "New Address: " + new_address + ", " + new_city + ", " + new_state + ", " + new_zip + ".";
                                //Confirm one more time before updating
                                //Popup panel
                                AlertDialog.Builder builder = new AlertDialog.Builder(MaillingActivity.this);
                                builder.setMessage(message)
                                        .setTitle(R.string.confirm_dialog_title)

                                        .setPositiveButton(R.string.confirm, new DialogInterface.OnClickListener() {
                                            public void onClick(DialogInterface dialog, int id) {
                                                // CONFIRM

                                                //Update database
                                                ConnectionHelper helper = new ConnectionHelper();
                                                Log.d("TAG", new_address);
                                                Log.d("TAG", patient.getId() + "");
                                                try {
                                                    //check Update
                                                    helper.UpdateMaillingAddress( new_address, new_city , new_state, new_zip, patient.getId());
                                                   // Log.d("TAG", "I am here!");
                                                    Toast.makeText(MaillingActivity.this, "New address is updated successfully", Toast.LENGTH_SHORT).show();
                                                    btnSaveNewAddress.setEnabled(false);
                                                    edAddress.setText(new_address);
                                                    edCity.setText(new_city);
                                                    edState.setText(new_state);
                                                    edZipCode.setText(new_zip);
                                                    edAddress.setEnabled(false);
                                                    edCity.setEnabled(false);
                                                    edState.setEnabled(false);
                                                    edZipCode.setEnabled(false);
                                                    //Update data and move to home
                                                    btnChangeAddress.setEnabled(true);
                                                    startActivity(new Intent(MaillingActivity.this, MainActivity.class));


                                                } catch (SQLException throwables) {
                                                    throwables.printStackTrace();
                                                    Toast.makeText(MaillingActivity.this, "Updating address was failed", Toast.LENGTH_SHORT).show();
                                                    String original_address = patient.getAddress();
                                                    String original_city = patient.getCity();
                                                    String original_state = patient.getState();
                                                    String original_zip = patient.getZip_code();
                                                    edAddress.setText(original_address);
                                                    edCity.setText(original_city);
                                                    edState.setText(original_state);
                                                    edZipCode.setText(original_zip);
                                                    edAddress.setEnabled(false);
                                                    edCity.setEnabled(false);
                                                    edState.setEnabled(false);
                                                    edZipCode.setEnabled(false);
                                                    btnSaveNewAddress.setEnabled(false);
                                                    btnChangeAddress.setEnabled(true);
                                                    spStates.setVisibility(View.INVISIBLE);
                                                }


                                            }
                                        })
                                        .setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
                                            public void onClick(DialogInterface dialog, int id) {
                                                // CANCEL
                                                // Get the old address
                                                String original_address = patient.getAddress();
                                                String original_city = patient.getCity();
                                                String original_state = patient.getState();
                                                String original_zip = patient.getZip_code();
                                                edAddress.setText(original_address);
                                                edCity.setText(original_city);
                                                edState.setText(original_state);
                                                edZipCode.setText(original_zip);
                                                edAddress.setEnabled(false);
                                                edCity.setEnabled(false);
                                                edState.setEnabled(false);
                                                edZipCode.setEnabled(false);
                                                btnSaveNewAddress.setEnabled(false);
                                                btnChangeAddress.setEnabled(true);
                                                spStates.setVisibility(View.INVISIBLE);
                                            }
                                        });
                                // Create the AlertDialog object and return it
                               builder.create().show();
                            }
                            }
                        }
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