package com.example.foodchoice;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.foodchoice.Models.MyDatabase;
import com.example.foodchoice.Models.User;

public class SignupTabFragment extends Fragment {

    EditText edname,edemail, edpass,edcon_pass;
    Button btn_signup;
    float v=0;

    MyDatabase db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        ViewGroup root = (ViewGroup) inflater.inflate(R.layout.signup_tab_fragment, container, false);

        edname=root.findViewById(R.id.eeeedname);
        edemail = root.findViewById(R.id.edemail);
      //  edmob_num = root.findViewById(R.id.edmob);
        edpass = root.findViewById(R.id.edpass);
        edcon_pass = root.findViewById(R.id.edcon_pass);
        btn_signup = root.findViewById(R.id.signup_btn);
        db=new MyDatabase(getContext());

        edemail.setTranslationX(800);
      //  edmob_num.setTranslationX(800);
        edpass.setTranslationX(800);
        edcon_pass.setTranslationX(800);
        btn_signup.setTranslationX(800);

        edemail.setAlpha(v);
      //  edmob_num.setAlpha(v);
        edpass.setAlpha(v);
        edcon_pass.setAlpha(v);
        btn_signup.setAlpha(v);

        edemail.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(300).start();
      //  edmob_num.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(500).start();
        edpass.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(500).start();
        edcon_pass.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(500).start();
        btn_signup.animate().translationX(0).alpha(1).setDuration(800).setStartDelay(700).start();




        btn_signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name=edname.getText().toString();
                String email=edemail.getText().toString();
        //        String phone=edmob_num.getText().toString();
                String password=edpass.getText().toString();
                String confirpassworm=edcon_pass.getText().toString();


                    User user=new User(name,email,password);
                    long a=db.insert_user(user);

                    if(a>0){
                        Toast.makeText(getContext(), "Register Successfully", Toast.LENGTH_SHORT).show();
                    }
                    else{
                        Toast.makeText(getContext(), "Failed", Toast.LENGTH_SHORT).show();
                    }


                    edname.setText("");
                    edemail.setText("");

                    edpass.setText("");
                    edcon_pass.setText("");


            }
        });


        return root;
    }
}
