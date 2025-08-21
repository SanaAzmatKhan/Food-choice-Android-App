package com.example.foodchoice;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.example.foodchoice.Models.MyDatabase;
import com.example.foodchoice.Models.User;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;

public class LogintabFragment extends Fragment {

    TextView  forgetPass,btn_login;
    EditText edemail,edpass;

    float v=0;

    MyDatabase db;

    @Nullable
    @Override
    public View onCreateView( LayoutInflater inflater,  ViewGroup container,  Bundle savedInstanceState) {

        ViewGroup root = (ViewGroup) inflater.inflate(R.layout.login_tab_fragment, container, false);

        edemail = root.findViewById(R.id.email);
        edpass = root.findViewById(R.id.pass);
        forgetPass = root.findViewById(R.id.forg_pass);
        btn_login = root.findViewById(R.id.login_btn);
        db=new MyDatabase(getContext());

        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email=edemail.getText().toString();
                String password=edpass.getText().toString();


                User user=db.authicatelogin(email,password);

                String isemail=user.getEmail();

                if(isemail!=null){

                    SharedPreferences sharedPreferences=getContext().getSharedPreferences("login",Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor=sharedPreferences.edit();

                    editor.putInt("ID",user.getId());
                    editor.putString("Name",user.getName());
                    editor.putString("Email",user.getEmail());
                    editor.apply();
                    editor.commit();
                    Intent intent=new Intent(getContext(),UserProfile.class);
                    startActivity(intent);
                }
            }
        });
        edemail.setTranslationX(800);
        edpass.setTranslationX(800);
        forgetPass.setTranslationX(800);
        btn_login.setTranslationX(800);

        edemail.setAlpha(v);
        edpass.setAlpha(v);
        forgetPass.setAlpha(v);
        btn_login.setAlpha(v);

        edemail.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(300).start();
        edpass.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(500).start();
        forgetPass.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(500).start();
        btn_login.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(700).start();


        return root;
    }
}
