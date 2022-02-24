package com.evanthai.insuranceappversion1.common;

import android.content.Context;
import android.net.ConnectivityManager;

public class Util {
    //check Internet connection class

    public static boolean connectionAvailable(Context context){
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if(connectivityManager != null && connectivityManager.getActiveNetworkInfo() != null){
            return connectivityManager.getActiveNetworkInfo().isAvailable();
        }else {
            return false;
        }

    }


}
