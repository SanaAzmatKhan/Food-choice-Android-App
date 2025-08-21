package com.example.foodchoice.Adapters;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.foodchoice.Models.MyDatabase;
import com.example.foodchoice.Models.Rec_Type;

import java.util.ArrayList;

public class CustomAdapter_Rec_Type extends ArrayAdapter<Rec_Type> {

    ArrayList<Rec_Type> arrayList;
    Context context;
    MyDatabase db;

    public CustomAdapter_Rec_Type(@NonNull Context context, ArrayList<Rec_Type> arrayList) {
        super(context, 0,arrayList);
        this.context= context;
        this.arrayList= arrayList;
    }

    @Override
    public int getCount() { return arrayList.size(); }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return super.getView(position, convertView, parent);
    }
}
