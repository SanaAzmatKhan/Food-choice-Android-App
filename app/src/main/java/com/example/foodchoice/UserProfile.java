package com.example.foodchoice;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class UserProfile extends AppCompatActivity {

    Button btn_logout,btn_viewrecipes,btn_watchvideos,btn_tips,btn_mealplan,btn_addrecipe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_profile);

        init();

        btn_logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                SharedPreferences preferences=getSharedPreferences("login", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor=preferences.edit();

                editor.clear();
                editor.apply();
                finish();


                Intent intent=new Intent(UserProfile.this,Login.class);

                startActivity(intent);


            }
        });

        btn_viewrecipes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent intent=new Intent(UserProfile.this,DashBoard.class);

                startActivity(intent);
            }
        });


        btn_tips.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent intent=new Intent(UserProfile.this,TipsActivity.class);

                startActivity(intent);
            }
        });

        btn_addrecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent intent=new Intent(UserProfile.this, AddRecipe.class);

                startActivity(intent);
            }
        });

        btn_mealplan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent intent=new Intent(UserProfile.this,MealPlan.class);

                startActivity(intent);
            }
        });

        btn_watchvideos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/channel/UCruWfd-zme4B5iytkmlu6yg"));
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.setPackage("com.google.android.youtube");
                startActivity(intent);
            }
        });

    }

    private void init() {

        btn_logout=findViewById(R.id.btn_logout);
        btn_viewrecipes=findViewById(R.id.btn_viewrecipes);
        btn_watchvideos=findViewById(R.id.btn_watchvideos);
        btn_tips= findViewById(R.id.btn_tips);
        btn_mealplan= findViewById(R.id.btn_mealplan);
        btn_addrecipe= findViewById(R.id.btn_addrecipe);

    }
}