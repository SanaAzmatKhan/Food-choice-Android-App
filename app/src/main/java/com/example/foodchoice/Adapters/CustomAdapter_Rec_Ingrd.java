package com.example.foodchoice.Adapters;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.example.foodchoice.Models.MyDatabase;
import com.example.foodchoice.Models.Rec_Ingrd;
import com.example.foodchoice.R;

import java.util.ArrayList;
import java.util.List;

public class CustomAdapter_Rec_Ingrd extends ArrayAdapter<Rec_Ingrd> {
    List<Rec_Ingrd> arrayList;
    Context context;
    MyDatabase db;
    private int layout;

    public CustomAdapter_Rec_Ingrd(@NonNull Context context, List<Rec_Ingrd> arrayList) {
        super(context, 0,arrayList);
        this.context = context;
        this.arrayList = arrayList;

        db=new MyDatabase(context);
    }
    public int getCount(){
        return arrayList.size();
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        View cview=convertView;
        ViewHolder viewHolder=new ViewHolder();
        ListView list;
       // if(cview==null){

            LayoutInflater inflater=(LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

            cview=inflater.inflate(layout,null);

         viewHolder.recipeimage=cview.findViewById(R.id.img_profile);
         viewHolder.recipename=cview.findViewById(R.id.recipe_name);
         viewHolder.recipe_ingrendient=cview.findViewById(R.id.recipe_ingrendient);
         viewHolder.btn=cview.findViewById(R.id.btn_profile);
        list=cview.findViewById(R.id.showlistView);
         cview.setTag(viewHolder);
       //  }
//         else{
//             viewHolder=(ViewHolder)cview.getTag();
//         }
         Rec_Ingrd food = arrayList.get(position);

        viewHolder.recipename.setText(food.getRi_name());
        viewHolder.recipe_ingrendient.setText(food.getRi_ingrd());

        byte[] foodImage = food.getRi_picture();
        Bitmap bitmap = BitmapFactory.decodeByteArray(foodImage, 0, foodImage.length);

        viewHolder.recipeimage.setImageBitmap(bitmap);

        return cview;
    }
    private class ViewHolder{
        ImageView recipeimage;
        TextView recipename,recipe_ingrendient;
        Button btn;
    }
}
