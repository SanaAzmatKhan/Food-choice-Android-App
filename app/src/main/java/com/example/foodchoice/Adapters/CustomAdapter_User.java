package com.example.foodchoice.Adapters;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.foodchoice.Models.MyDatabase;
import com.example.foodchoice.Models.User;

import java.util.ArrayList;

public class CustomAdapter_User extends ArrayAdapter<User> {
    ArrayList<User> arrayList;
    Context context;
    MyDatabase db;

    public CustomAdapter_User(@NonNull Context context, ArrayList<User> arrayList) {
        super(context, 0, arrayList);
        this.context = context;
        this.arrayList = arrayList;
    }

    @Override
    public int getCount() {
        return arrayList.size();
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return super.getView(position, convertView, parent);
    }
}
