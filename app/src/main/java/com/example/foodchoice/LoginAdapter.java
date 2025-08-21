package com.example.foodchoice;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

public class LoginAdapter extends FragmentPagerAdapter {

    private Context myContext;
    int totalTabs;

    public LoginAdapter(FragmentManager fm, Context context, int totalTabs) {
        super(fm);
        this.myContext = context;
        this.totalTabs = totalTabs;
    }

@NonNull
public Fragment getItem(int position){

switch (position){

    case 0: {

        LogintabFragment loginTabFragment = new LogintabFragment();
        return loginTabFragment;

    }
    case 1: {
        SignupTabFragment signupTabFragment = new SignupTabFragment();
        return signupTabFragment;

    }
    default:

    return  null;

}

}
    @Override
    public int getCount() {
        return totalTabs;

    }
}
