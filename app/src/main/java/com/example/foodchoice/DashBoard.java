package com.example.foodchoice;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;

import com.example.foodchoice.Adapters.CustomAdapter_Rec_Ingrd;
import com.example.foodchoice.Models.MyDatabase;
import com.example.foodchoice.Models.Rec_Ingrd;

import java.util.ArrayList;
import java.util.List;

public class DashBoard extends AppCompatActivity {

    private static final String TAG = "";
    private RecyclerView recyclerView;
    private StaticRvAdapter staticRvAdapter;
    ListView showListView;
    ImageView personicon;
    MyDatabase db;
    CustomAdapter_Rec_Ingrd customAdapter_rec_ingrd;
    ArrayList<Rec_Ingrd> list;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dash_board);
        db=new MyDatabase(this);
        final ArrayList<StaticRvModel> item = new ArrayList<>();
        item.add(new StaticRvModel(R.drawable.chicken1, "Chicken"));
        item.add(new StaticRvModel(R.drawable.mutton1, "Mutton"));
        item.add(new StaticRvModel(R.drawable.beaf1, "Beaf"));
        item.add(new StaticRvModel(R.drawable.vegetable1, "Vegetable"));
        item.add(new StaticRvModel(R.drawable.fastfood1, "Other"));

       // Cursor cursor =db.getData("SELECT *FROM Rec_Ingrd");

       // list=new ArrayList<>();
      //  while (cursor.moveToNext()) {
          //  int id = cursor.getInt(cursor.getColumnIndex("ri_id"));
          //  String name = cursor.getString(cursor.getColumnIndex("ri_name"));
          //  String i_detail = cursor.getString(cursor.getColumnIndex("ri_ingrd"));
          //  String r_detail = cursor.getString(cursor.getColumnIndex("ri_recipe"));
          //  int recipe_type_id =Integer.parseInt(cursor.getString(cursor.getColumnIndex("rtf_id")));
         //   byte[] image = cursor.getBlob(cursor.getColumnIndex("ri_picture"));

         //   list.add(new  Rec_Ingrd(id, name,i_detail, r_detail, recipe_type_id, image));
       // }

       // Log.d(TAG, "onCreate: "+list);
       // ArrayAdapter<Rec_Ingrd> adapter_rec_ingrd=new CustomAdapter_Rec_Ingrd<Rec_Ingrd>(this,list);
     //   customAdapter_rec_ingrd=new CustomAdapter_Rec_Ingrd(getApplicationContext(),list);
      //  showListView.setAdapter(customAdapter_rec_ingrd);
      //  recyclerView = findViewById(R.id.rv_1);
      //  showListView = findViewById(R.id.showlistView);
      //  staticRvAdapter = new StaticRvAdapter(item);
       // recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
      //  recyclerView.setAdapter(staticRvAdapter);

      //  personicon=findViewById(R.id.person_icon);

        personicon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
    }
}