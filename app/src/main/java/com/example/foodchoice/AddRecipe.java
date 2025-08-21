package com.example.foodchoice;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.foodchoice.Models.MyDatabase;
import com.example.foodchoice.Models.Rec_Ingrd;
import com.example.foodchoice.Models.Rec_Type;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;

public class AddRecipe extends AppCompatActivity implements View.OnClickListener{

    Button add_img,btn_insert;
    EditText rec_name,ing_detail,Rec_detail,Rec_link;
    int id;
    MyDatabase db;
    ArrayList<Rec_Type> rec_typeArrayList;
    Spinner recipe_type_spinner;
    ImageView imageView;

    final int REQUEST_CODE_GALLERY = 999;
    int recipe_type_id;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add__recipe);

        imageView = (ImageView) findViewById(R.id.imageView);
        rec_name = findViewById(R.id.rec_name);
        ing_detail = findViewById(R.id.ing_detail);
        Rec_detail = findViewById(R.id.Rec_detail);
        Rec_link = findViewById(R.id.Rec_link);

        db = new MyDatabase(this);
        rec_typeArrayList=db.getAllRecipeType();
        recipe_type_spinner=findViewById(R.id.RecipetypeSpinner);
        btn_insert = findViewById(R.id.btn_insert);
        add_img = findViewById(R.id.add_img);


        add_img.setOnClickListener(this);

        recipe_type_spinner.setAdapter(RecipeTypeAdapater);

        recipe_type_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                recipe_type_id=rec_typeArrayList.get(i).getId();

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });


        add_img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ActivityCompat.requestPermissions(
                        AddRecipe.this,
                        new String[]{Manifest.permission.READ_EXTERNAL_STORAGE},
                        REQUEST_CODE_GALLERY
                );
            }
        });
        btn_insert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                String name = rec_name.getText().toString();
                String i_detail = ing_detail.getText().toString();
                String r_detail = Rec_detail.getText().toString();
                String r_link = Rec_link.getText().toString();


                byte[] image=imageViewToByte(imageView);


                Rec_Ingrd rcin=new Rec_Ingrd(name,i_detail,r_detail,recipe_type_id,image);

                long a=db.insert_re_Ingrd(rcin);

                if(a>0){
                    Toast.makeText(AddRecipe.this, "Add Recipe Successfully", Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(AddRecipe.this, "Failed", Toast.LENGTH_SHORT).show();
                }


            }
        });

    }

    @Override
    public void onClick(View v) {

        String name = rec_name.getText().toString();
        String i_detail = ing_detail.getText().toString();
        String r_detail = Rec_detail.getText().toString();
        String r_link = Rec_link.getText().toString();

    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        if(requestCode == REQUEST_CODE_GALLERY && resultCode == RESULT_OK && data != null){
            Uri uri = data.getData();

            try {
                InputStream inputStream = getContentResolver().openInputStream(uri);

                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                imageView.setImageBitmap(bitmap);

            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }

        super.onActivityResult(requestCode, resultCode, data);
    }
    public static byte[] imageViewToByte(ImageView image) {
        Bitmap bitmap = ((BitmapDrawable)image.getDrawable()).getBitmap();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        return byteArray;
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {

        if(requestCode == REQUEST_CODE_GALLERY){
            if(grantResults.length >0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                startActivityForResult(intent, REQUEST_CODE_GALLERY);
            }
            else {
                Toast.makeText(getApplicationContext(), "You don't have permission to access file location!", Toast.LENGTH_SHORT).show();
            }
            return;
        }

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }





    private BaseAdapter RecipeTypeAdapater=new BaseAdapter() {
        @Override
        public int getCount() {
            return rec_typeArrayList.size();
        }

        @Override
        public Object getItem(int i) {
            return rec_typeArrayList.get(i);
        }

        @Override
        public long getItemId(int i) {
            return i;
        }

        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {
            RecipeHolder holder;
            View roleView=view;
            if(roleView==null){
                roleView=getLayoutInflater().inflate(R.layout.row_recipe_type_spinner,viewGroup,false);

                holder=new RecipeHolder();
                //    holder.TXT_ROLE_ID=roleView.findViewById(R.id.roleId);
                holder.TXT_VENU_NAME=roleView.findViewById(R.id.txtRecipeTypeName);
                roleView.setTag(holder);
            }
            else{
                holder=(RecipeHolder) roleView.getTag();

            }
            Rec_Type roleeee=rec_typeArrayList.get(i);

            //     holder.TXT_ROLE_ID.setText(String.valueOf(roleeee.getRole_ID()));
            holder.TXT_VENU_NAME.setText(roleeee.getName());

            return roleView;
        }
        class RecipeHolder{
            private TextView TXT_VENU_ID;
            private TextView TXT_VENU_NAME;
        }

    };

}