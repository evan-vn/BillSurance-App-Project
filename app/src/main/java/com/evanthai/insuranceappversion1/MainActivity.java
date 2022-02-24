package com.evanthai.insuranceappversion1;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;

import com.evanthai.insuranceappversion1.menu.AboutActivity;
import com.evanthai.insuranceappversion1.menu.ProfileActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        //set Toolbar
        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        //Making the home button in toolbar
        //getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        //getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_home);
        getSupportActionBar().setTitle("Home");


    }

    //Create Toolbar


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        //Inflate the menu
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return super.onCreateOptionsMenu(menu);
    }
    //Handle click on toolbar buttons


    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getItemId()){
            case R.id.action_notification:
                Toast.makeText(this, "Notification clicked", Toast.LENGTH_SHORT).show();
                return true;
            case R.id.action_profile:
                Toast.makeText(this, "profile clicked", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(MainActivity.this, ProfileActivity.class));
                return true;
            case R.id.action_statement:
                Toast.makeText(this, "Statement clicked", Toast.LENGTH_SHORT).show();
                return true;
            case R.id.action_history:
                Toast.makeText(this, "History clicked", Toast.LENGTH_SHORT).show();
                return true;
            case R.id.action_help:
                Toast.makeText(this, "Help clicked", Toast.LENGTH_SHORT).show();
                return true;
                case R.id.action_about:
                Toast.makeText(this, "About clicked", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(MainActivity.this, AboutActivity.class));
                return true;
            case R.id.action_logout:
                Toast.makeText(this, "Log out clicked", Toast.LENGTH_SHORT).show();
                finishAffinity();
                return true;

            default:

        }

        return super.onOptionsItemSelected(item);
    }
}