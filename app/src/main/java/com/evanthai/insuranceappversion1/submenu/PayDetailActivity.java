package com.evanthai.insuranceappversion1;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;

import com.evanthai.insuranceappversion1.connection.ConnectionHelper;
import com.evanthai.insuranceappversion1.models.DetailModel;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class PayDetailActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    CardViewDetail cardViewDetail;
    ArrayList<DetailModel> detailModelArrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pay_detail);


        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();

        // Customize the back button
        actionBar.setHomeAsUpIndicator(R.drawable.ic_back);

        // showing the back button in action bar
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setTitle("Payment Detail");
        try {
            InitializeCardview();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }


    }

    private void InitializeCardview() throws SQLException {
        recyclerView = findViewById(R.id.recycleView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        detailModelArrayList = new ArrayList<>();
        //Get bill id from main
        int billID = getIntent().getIntExtra("billid", 0);
        //Call get detail list
        ConnectionHelper helper = new ConnectionHelper();
        detailModelArrayList = helper.getTransactionDetail(billID);
        Log.d("TAG" , detailModelArrayList.size() + " -Size");
        if(detailModelArrayList != null){
            cardViewDetail = new CardViewDetail(detailModelArrayList, this);
            recyclerView.setAdapter(cardViewDetail);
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