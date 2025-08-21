package com.example.foodchoice;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;
import com.example.foodchoice.Models.MyDatabase;
import com.example.foodchoice.Models.User;


public class SplashActivity extends AppCompatActivity {

    ImageView logo,splashImg;
    TextView appName;
    LottieAnimationView lottieAnimationView;
    String keychannel="login";
    SharedPreferences sharedPreferences;
    MyDatabase db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
db=new MyDatabase(this);

        logo = findViewById(R.id.logo);
        appName = findViewById(R.id.app_name);
        splashImg= findViewById(R.id.bg_img);
        lottieAnimationView = findViewById(R.id.lottie);


        logo.animate().translationY(-1600).setDuration(1000).setStartDelay(4000);
        splashImg.animate().translationY(-1600).setDuration(1000).setStartDelay(4000);
        appName.animate().translationY(-1600).setDuration(1000).setStartDelay(4000);
        lottieAnimationView.animate().translationY(-1600).setDuration(1000).setStartDelay(4000);

        sharedPreferences=getSharedPreferences(keychannel,MODE_PRIVATE);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                int U_id=sharedPreferences.getInt("ID",0);
                if(U_id!=0) {
                    Intent intent = new Intent(SplashActivity.this, UserProfile.class);
                    startActivity(intent);
                    finish();
                }
                else{
                    Intent intent = new Intent(SplashActivity.this, Login.class);
                    startActivity(intent);
                    finish();


                }


            }
        }, 6000);




    }
}