package com.evanthai.insuranceappversion1;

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

import com.evanthai.insuranceappversion1.common.RegularFunctions;
import com.evanthai.insuranceappversion1.models.CardModel;
import com.evanthai.insuranceappversion1.models.ModelPatient;

public class MakePaymentActivity extends AppCompatActivity {
    TextView txtAddCard, txtCardAdded;
    Button btnSubmit;
    RegularFunctions regularFunctions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_make_payment);
        //Declare
        txtAddCard = findViewById(R.id.lbAddCard);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtCardAdded = findViewById(R.id.txtCardNumAdded);


        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();

        // Customize the back button
        actionBar.setHomeAsUpIndicator(R.drawable.ic_back);

        // showing the back button in action bar
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setTitle("Make Payment");


        txtAddCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MakePaymentActivity.this, AddCardActivity.class);
                startActivity(intent);
            }
        });

        CardModel cardModel = (CardModel) getIntent().getSerializableExtra("cardInfo");
            if(cardModel != null) {
                String cardNum = String.valueOf(cardModel.getCardNumber());
                String maskNum = regularFunctions.maskCreditNum(cardNum);
                Log.d("TAG", cardNum);
                txtCardAdded.setText(maskNum);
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