package com.evanthai.insuranceappversion1;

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

import com.airbnb.lottie.LottieAnimationView;
import com.evanthai.insuranceappversion1.common.CheckCardNumber;
import com.evanthai.insuranceappversion1.common.CheckExpirationDate;
import com.evanthai.insuranceappversion1.common.RegularFunctions;
import com.evanthai.insuranceappversion1.models.CardModel;

import java.util.Calendar;
import java.util.Locale;

public class AddCardActivity extends AppCompatActivity {
    EditText txtCardNumber, txtExpired, txtCVV, txtCardHolder;
    Button btnAddCard;
    LottieAnimationView cardAnimation;
    CheckCardNumber checkCardNumber;
    CheckExpirationDate checkExpirationDate;
    RegularFunctions regularFunctions;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_card);
        txtCardNumber = findViewById(R.id.txtCardNumber);
        txtExpired = findViewById(R.id.txtExpirationDate);
        txtCVV = findViewById(R.id.txtCVVCode);
        txtCardHolder = findViewById(R.id.txtCardHolder);
        btnAddCard = findViewById(R.id.btnAddCard);
        cardAnimation = findViewById(R.id.visaCardAnimation);

        //set Toolbar
        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();

        // Customize the back button
        actionBar.setHomeAsUpIndicator(R.drawable.ic_back);

        // showing the back button in action bar
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setTitle("Add New Card");

        btnAddCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name_card = "";
                if(txtCardNumber.getText().toString().equals("")){
                    Toast.makeText(AddCardActivity.this, "Please enter card numbers", Toast.LENGTH_SHORT).show();
                }else if(!txtCardNumber.getText().toString().equals("")){
                   long digits = checkCardNumber.isLongDigits(txtCardNumber.getText().toString().trim());
                   if(digits == 0){
                       Toast.makeText(AddCardActivity.this, "Please enter only digits", Toast.LENGTH_SHORT).show();
                   }else{
                       if(!checkCardNumber.is_valid(digits)){
                           Toast.makeText(AddCardActivity.this, "Card number is not valid", Toast.LENGTH_SHORT).show();
                       }else{

                           if(txtExpired.getText().toString().equals("")){
                               Toast.makeText(AddCardActivity.this, "Please enter expiration date", Toast.LENGTH_SHORT).show();
                           }else if(!txtExpired.getText().toString().equals("")){

                               if(!checkExpirationDate.is_valid(txtExpired.getText().toString().trim())){
                                   Toast.makeText(AddCardActivity.this, "Please enter follow this format ##/##", Toast.LENGTH_SHORT).show();
                               }else{
                                   if(!checkExpirationDate.is_not_expired(txtExpired.getText().toString().trim())){
                                       Toast.makeText(AddCardActivity.this, "Your card was expired", Toast.LENGTH_SHORT).show();
                                   }else{
                                       if(txtCVV.getText().toString().equals("")){
                                           Toast.makeText(AddCardActivity.this, "Please enter CVV code", Toast.LENGTH_SHORT).show();
                                       }else{
                                           if(!regularFunctions.isValid((txtCVV.getText().toString().trim()), 3)){
                                               Toast.makeText(AddCardActivity.this, "Please enter only 3 digits", Toast.LENGTH_SHORT).show();
                                           }else{
                                               if(txtCardHolder.getText().toString().equals("")){
                                                   Toast.makeText(AddCardActivity.this, "Please enter card holder", Toast.LENGTH_SHORT).show();
                                               }else{
                                                   //Display card
                                                   Log.d("TAG", "Get here");
                                                   name_card = checkCardNumber.getName();
                                                   Log.d("TAG", name_card);
                                                   String card_num = txtCardNumber.getText().toString().trim();
                                                   String expired = txtExpired.getText().toString().trim();
                                                   String cvv = txtCVV.getText().toString().trim();
                                                   String holder = txtCardHolder.getText().toString().trim().toUpperCase(Locale.ROOT);
                                                   String message = "Card number: " + card_num + ".\nExpiration date: " + expired + "; CVV code: " + cvv + ".\nCard holder: " + holder + ".\n" + name_card;
                                                   //Confirm one more time before updating
                                                   //Popup panel
                                                   AlertDialog.Builder builder = new AlertDialog.Builder(AddCardActivity.this);
                                                   builder.setMessage(message)
                                                           .setTitle("Confirm Card Information")
                                                           .setPositiveButton("Correct", new DialogInterface.OnClickListener() {
                                                               @Override
                                                               public void onClick(DialogInterface dialogInterface, int i) {
                                                                   //push that information to next screen
                                                                   Toast.makeText(AddCardActivity.this, "Card is added!", Toast.LENGTH_SHORT).show();
                                                                   CardModel cardModel = new CardModel(holder, Long.parseLong(card_num), expired, Integer.parseInt(cvv));
                                                                   Log.d("TAG", cardModel.toString());
                                                                   Intent intent = new Intent(AddCardActivity.this, MakePaymentActivity.class);
                                                                    intent.putExtra("cardInfo", cardModel);
                                                                   startActivity(intent);


                                                                   // Toast.makeText(AddCardActivity.this, "System failed.....", Toast.LENGTH_SHORT).show();
                                                               }
                                                           })
                                                           .setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                                                               @Override
                                                               public void onClick(DialogInterface dialogInterface, int i) {
                                                                   // dimiss

                                                               }
                                                           });
                                                   builder.create().show();






                                               }
                                           }
                                       }
                                   }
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