package com.evanthai.insuranceappversion1.entry;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import com.evanthai.insuranceappversion1.R;


public class SplashActivity extends AppCompatActivity {
    private ImageView ivSplashScreen;
    private TextView tvSplash, tvVersion;
    private Animation animation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        if(getSupportActionBar() != null){
            getSupportActionBar().hide();
        }

        ivSplashScreen = findViewById(R.id.ivSplash);
        tvSplash = findViewById(R.id.tvSplash);
        tvVersion = findViewById(R.id.tvVersion);
        animation = AnimationUtils.loadAnimation(this, R.anim.splash_animation);
        animation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                finish();
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });

    }

    @Override
    protected void onStart() {
        super.onStart();
        ivSplashScreen.startAnimation(animation);
        tvSplash.startAnimation(animation);
        tvVersion.startAnimation(animation);
    }
}