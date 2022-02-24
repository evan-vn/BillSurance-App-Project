package com.evanthai.insuranceappversion1.common;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.evanthai.insuranceappversion1.R;

public class CheckInternetActivity extends AppCompatActivity {
    TextView tvConnection;
    ProgressBar pbConnection;
    private ConnectivityManager.NetworkCallback networkCallback;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_check_internet);

        tvConnection = findViewById(R.id.tvConnection);
        pbConnection = findViewById(R.id.pbConnectionMessage);
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
            networkCallback = new ConnectivityManager.NetworkCallback(){
                @Override
                public void onAvailable(@NonNull Network network) {
                    super.onAvailable(network);
                    finish();
                }

                @Override
                public void onLost(@NonNull Network network) {
                    super.onLost(network);
                    tvConnection.setText("Check Internet Connection");
                }
            };

            ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(CONNECTIVITY_SERVICE);
            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .build(), networkCallback);

        }
    }
    public void btnRetryClick(View v){
        pbConnection.setVisibility(View.VISIBLE);
        if(Util.connectionAvailable(this)){
            finish();
        }else{
            new android.os.Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    pbConnection.setVisibility(View.GONE);
                }
            }, 1000);
        }
    }

    public void btnCloseClick(View v){
        finishAffinity();
    }



}