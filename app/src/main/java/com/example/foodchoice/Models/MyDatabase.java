package com.example.foodchoice.Models;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;

import java.util.ArrayList;

import static android.content.ContentValues.TAG;

public class MyDatabase extends SQLiteOpenHelper {

        //DATABASE NAME
    public static final String DATABASE_NAME = "MyDatabase.db";
    private Context context;
        // DATABASE VERSION
    private static final int DATABASE_VERSION = 1;

        // TABLE NAME
    public static final String TABLE_USER = "User";
    public static final String TABLE_REC_TYPE = "Rec_Type";
    public static final String TABLE_REC_INGRD = "Rec_Ingrd";

        // COLUMN NAME TABLE USER
    public static final String COL_U_ID = "u_id";
    public static final String COL_U_NAME = "u_name";
    public static final String COL_U_EMAIL = "u_email";
    public static final String COL_U_PASSWORD = "u_password";

        // COLUMN NAME TABLE REC TYPE
    public static final String COL_RT_ID = "rt_id";
    public static final String COL_RT_NAME = "rt_name";

    //COLUMN NAME TABLE REC INGRD
    public static final String COL_RI_ID = "ri_id";
    public static final String COL_RI_NAME = "ri_name";
    public static final String COL_RI_INGRD = "ri_ingrd";
    public static final String COL_RI_REC = "ri_recipe";
    public static final String COL_RTF_ID = "rtf_id";
    public static final String COL_RI_Picture = "ri_picture";

    // CREATE TABLE USER
    public static final String CREATE_TABLE_USER = "Create table "+TABLE_USER+" ("+COL_U_ID+" INTEGER PRIMARY KEY AUTOINCREMENT, "+COL_U_NAME+" text , "+COL_U_EMAIL+" text , "+COL_U_PASSWORD+" text)";

    // CREATE TABLE REC TYPE
    public static final String CREATE_TABLE_RT = "Create table "+TABLE_REC_TYPE+" ("+COL_RT_ID+" INTEGER PRIMARY KEY AUTOINCREMENT, "+COL_RT_NAME+" text )";

    // CREATE TABLE REC INGRD
    public static final String CREATE_TABLE_RI = "Create table "+TABLE_REC_INGRD+" ("+COL_RI_ID+" INTEGER PRIMARY KEY AUTOINCREMENT, "+COL_RI_NAME+" text, "+COL_RI_INGRD+" text ,"+COL_RTF_ID+" INTEGER,"+COL_RI_Picture+" blob, "+COL_RI_REC+" text , FOREIGN KEY("+COL_RTF_ID+") REFERENCES "+TABLE_REC_TYPE+"("+COL_RT_ID+") )";

    public static final String INSERT_RT="INSERT INTO Rec_Type VALUES (1,'Mutton'),(2,'Chicken'),(3,'Beef'),(4,'Vegtable'),(5,'Other')";

    public MyDatabase(Context context) {

        super(context, DATABASE_NAME, null, 1);
        this.context=context;
    }

        //On Crete DB Method
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        // CREATING REQUIRED TABLES
        sqLiteDatabase.execSQL(CREATE_TABLE_USER);
        sqLiteDatabase.execSQL(CREATE_TABLE_RT);
        sqLiteDatabase.execSQL(CREATE_TABLE_RI);
         sqLiteDatabase.execSQL(INSERT_RT);
        Toast.makeText(this.context, "Insert Recipt Type Successfully", Toast.LENGTH_SHORT).show();

    }

    //On Upgrade Db Method
    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

        try{
        // ON UPGRADE DROP OLDER TABLES
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_REC_TYPE);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_REC_INGRD);
            sqLiteDatabase.execSQL(INSERT_RT);

            Toast.makeText(this.context, "Insert Recipt Type Successfully", Toast.LENGTH_SHORT).show();

            // CREATE NEW TABLES ON UPGRADE
        onCreate(sqLiteDatabase);}
        catch (Exception e){
            Log.d(TAG, "onCreate: "+e.getMessage());
        }
    }
    public ArrayList<Rec_Type> getAllRecipeType(){

        SQLiteDatabase db;
        ArrayList<Rec_Type> rec_typeArrayList=new ArrayList<Rec_Type>();


            db=getReadableDatabase();

            Cursor cursor=db.rawQuery("SELECT * FROM "+TABLE_REC_TYPE,new String[]{});

            while(cursor.moveToNext()){

                int id=Integer.parseInt(cursor.getString(cursor.getColumnIndex(COL_RT_ID)));
                String name=cursor.getString(cursor.getColumnIndex(COL_RT_NAME));

                Rec_Type rec=new Rec_Type(id,name);

                rec_typeArrayList.add(rec);

            }

        return rec_typeArrayList;

    }
        //Table User Insert Method
    public long insert_user(User user)
    {
        SQLiteDatabase db ;
        try
        {
            db = getWritableDatabase();
            ContentValues cv = new ContentValues();

            cv.put(COL_U_NAME,user.getName());
            cv.put(COL_U_EMAIL,user.getEmail());
            cv.put(COL_U_PASSWORD,user.getPassword());

            long row = db.insert(TABLE_USER,null , cv);
            return row;

        }
        catch(Exception e)
        {
            Log.d(TAG, "insert_user: "+e.getMessage());
        }
        return 1;
    }

        //table User Login Method
    public User authicatelogin(String name,String password){

        SQLiteDatabase db;
        User user=null;
        try{
            db=getReadableDatabase();
            String sql="SELECT *FROM User where u_email='"+name+"' AND u_password='"+password+"'";
            Cursor cursor;

            cursor=db.rawQuery(sql,null);

            if(cursor.moveToNext()){

                int id=Integer.parseInt(cursor.getString(cursor.getColumnIndex(COL_U_ID)));
                String nameee=cursor.getString(cursor.getColumnIndex(COL_U_NAME));
                String email=cursor.getString(cursor.getColumnIndex(COL_U_EMAIL));
                String passwordddd=cursor.getString(cursor.getColumnIndex(COL_U_PASSWORD));


                user=new User(id,nameee,email,passwordddd);

                return user;

            }



        }
        catch(Exception ex){

            Log.d(TAG, "authicatelogin: "+ex.getMessage());
        }
        return null;
    }

        // Table User Fetch Array Method
    public ArrayList<User> fetch_user()
    {
        SQLiteDatabase db ;
        ArrayList<User> arrayList = new ArrayList<>();
        try {

            db = getReadableDatabase();
            Cursor cursor = null;
            String query = "Select * from " + TABLE_USER;
            cursor = db.rawQuery(query, null);

            while (cursor.moveToNext()) {

                int id = Integer.parseInt(cursor.getString(cursor.getColumnIndex(COL_U_ID)));
                String name = cursor.getString(cursor.getColumnIndex(COL_U_NAME));
                String email = cursor.getString(cursor.getColumnIndex(COL_U_EMAIL));
                String pass = cursor.getString(cursor.getColumnIndex(COL_U_PASSWORD));

                User user = new User(id , name , email , pass);
                arrayList.add(user);

                // Toast.makeText(context, " abc "+name+" "+email , Toast.LENGTH_SHORT).show();

            }

            return arrayList;
        }
        catch(Exception ex)
        {
            Log.d(TAG, "fetch_user: "+ex.getMessage());
            // Toast.makeText(context, "Error "+ex.getMessage(), Toast.LENGTH_SHORT).show();
        }

        return arrayList;
    }

        //Table User Fetch by ID Method
    public User fetch_user_by_id(int id1)
    {
        SQLiteDatabase db ;
        ArrayList<User> arrayList = new ArrayList<>();
        User user = null;
        try {

            db = getReadableDatabase();
            Cursor cursor = null;
            String query = "Select * from " + TABLE_USER+ " where "+COL_U_ID +" = "+id1;
            cursor = db.rawQuery(query, null);

            int id = Integer.parseInt(cursor.getString(cursor.getColumnIndex(COL_U_ID)));
            String name = cursor.getString(cursor.getColumnIndex(COL_U_NAME));
            String email = cursor.getString(cursor.getColumnIndex(COL_U_EMAIL));
            String pass = cursor.getString(cursor.getColumnIndex(COL_U_PASSWORD));

            user = new User(id,name,email,pass);

            return user;
        }
        catch (Exception e)
        {
            Log.d(TAG, "fetch_user_by_id: "+e.getMessage());
        }
        return user;
    }

    //Table User Update Method
    public int update_user(User user)
    {
        SQLiteDatabase db;
        try {

            db = getWritableDatabase();
            ContentValues cv = new ContentValues();
            cv.put(COL_U_NAME,user.getName());
            cv.put(COL_U_EMAIL,user.getEmail());
            cv.put(COL_U_PASSWORD,user.getPassword());

            String where = COL_U_ID +"=?";
            String[] whereArgs = new String[]{String.valueOf(user.getId())};

            int a = db.update(TABLE_USER,cv,where,whereArgs);
            return a;
        }
        catch(Exception e)
        {
            Log.d(TAG, "update_user: "+e.getMessage());
        }
        return 1;
    }

    //Table User Delete Method
    public int delete_user(int id_del) {

        SQLiteDatabase db ;
        try{
            db = getWritableDatabase();
            //"delete from User where id = 2"

            String where = COL_U_ID + "=?";
            String[] whereArg = new String[]{String.valueOf(id_del)};

            int a = db.delete(TABLE_USER,where,whereArg);
            return a;
        }

        catch (Exception e)
        {
            Log.d(TAG, "delete_user: " + e.getMessage());
           // Toast.makeText(context, ""+ex.getMessage(), Toast.LENGTH_SHORT).show();
        }

        return 1;

    }

    //Table Recipe Ingredients Insert Method
    public long insert_re_Ingrd(Rec_Ingrd rec_ingrd)
    {
        SQLiteDatabase db ;
        try
        {
            db = getWritableDatabase();
            ContentValues cv = new ContentValues();

            cv.put(COL_RI_NAME,rec_ingrd.getRi_name());
            cv.put(COL_RI_INGRD,rec_ingrd.getRi_ingrd());
            cv.put(COL_RI_REC,rec_ingrd.getRi_recipe());
            cv.put(COL_RI_Picture,rec_ingrd.getRi_picture());
            cv.put(COL_RTF_ID,rec_ingrd.getRtf_id());

            long row = db.insert(TABLE_REC_INGRD,null , cv);
            return row;

        }
        catch(Exception e)
        {
            Log.d(TAG, "insert_re_Ingrd: "+e.getMessage());
        }
        return 1;
    }





    //Table Recipe Ingredients Fetch Array Method
//    public ArrayList<Rec_Ingrd> fetch_rec_Ingrd(){
//
//        SQLiteDatabase db ;
//        ArrayList<Rec_Ingrd> arrayList = new ArrayList<>();
//        Rec_Ingrd rec_Ingrd = null;
//        try {
//
//            db = getReadableDatabase();
//            Cursor cursor = null;
//            String query = "Select * from " + TABLE_REC_INGRD ;
//            cursor = db.rawQuery(query, new String[]{});
//
//            while(cursor.moveToNext()) {
//
//                int ri_id= Integer.parseInt(cursor.getString(cursor.getColumnIndex(COL_RI_ID)));
//                String ri_name = cursor.getString(cursor.getColumnIndex(COL_RI_NAME));
//                String ri_ingrd = cursor.getString(cursor.getColumnIndex(COL_RI_INGRD));
//                String ri_recipe = cursor.getString(cursor.getColumnIndex(COL_RI_REC));
//                int rtf_id=Integer.parseInt(cursor.getString(cursor.getColumnIndex(COL_RTF_ID)));
//                byte[] ri_picture = cursor.getBlob(cursor.getColumnIndex(COL_RI_Picture));
//
//                Rec_Ingrd rec_ingrd=new Rec_Ingrd(ri_id,ri_name,ri_ingrd,ri_recipe,rtf_id,ri_picture);
//                arrayList.add(rec_ingrd);
//            }
//            return arrayList;
//        }
//        catch (Exception e)
//        {
//            Log.d(TAG, "fetch_rec_Ingrd: "+e.getMessage());
//        }
//        return arrayList;
//    };

    public Cursor getData(String sql){
        SQLiteDatabase database = getReadableDatabase();
        return database.rawQuery(sql, new String[]{});
    }




    //Table Recipe Ingredients Fetch by ID Method
    public Rec_Ingrd fetch_Rec_Ingrd_by_id(int id1)
    {
        SQLiteDatabase db ;
        ArrayList<Rec_Ingrd> arrayList = new ArrayList<>();
        Rec_Ingrd rec_ingrd = null;
        try {

            db = getReadableDatabase();
            Cursor cursor = null;
            String query = "Select * from " + TABLE_REC_INGRD+ " where "+COL_RI_ID +" = "+id1;
            cursor = db.rawQuery(query, null);

            int id = Integer.parseInt(cursor.getString(cursor.getColumnIndex(COL_RI_ID)));
            String name = cursor.getString(cursor.getColumnIndex(COL_RI_NAME));
            String ingrd = cursor.getString(cursor.getColumnIndex(COL_RI_INGRD));
            String recipe = cursor.getString(cursor.getColumnIndex(COL_RI_REC));
            String ri_pic=cursor.getString(cursor.getColumnIndex(COL_RI_Picture));
            int rtf_id =Integer.parseInt(cursor.getString(cursor.getColumnIndex(COL_RTF_ID)));
            rec_ingrd = new Rec_Ingrd(id,name,ingrd,recipe,rtf_id,ri_pic);

            return rec_ingrd;
        }
        catch (Exception e)
        {
            Log.d(TAG, "fetch_Rec_Ingrd_by_id: "+e.getMessage());
        }
        return rec_ingrd;
    }

    //Table RECIPE INGREDIENTS Update Method
    public int update_rec_ingrd(Rec_Ingrd rec_ingrd)
    {
        SQLiteDatabase db;
        try {

            db = getWritableDatabase();
            ContentValues cv = new ContentValues();
            cv.put(COL_RI_NAME,rec_ingrd.ri_name);
            cv.put(COL_RI_INGRD,rec_ingrd.ri_ingrd);
            cv.put(COL_RI_REC,rec_ingrd.ri_recipe);
            cv.put(COL_RTF_ID,rec_ingrd.rtf_id);
            cv.put(COL_RI_Picture,rec_ingrd.ri_picture);

            String where = COL_RI_ID +"=?";
            String[] whereArgs = new String[]{String.valueOf(rec_ingrd.getId())};

            int a = db.update(TABLE_REC_INGRD,cv,where,whereArgs);
            return a;
        }
        catch(Exception e)
        {
            Log.d(TAG, "update_rec_ingrd: "+e.getMessage());
        }
        return 1;
    }

    //Table RECIPE INGREDIENTS Delete Method
    public int delete_rec_ingrd(int id_del) {

        SQLiteDatabase db ;
        try{
            db = getWritableDatabase();
            //"delete from User where id = 2"

            String where = COL_RI_ID + "=?";
            String[] whereArg = new String[]{String.valueOf(id_del)};

            int a = db.delete(TABLE_REC_INGRD,where,whereArg);
            return a;
        }

        catch (Exception e)
        {
            Log.d(TAG, "delete_rec_ingrd: " + e.getMessage());
            // Toast.makeText(context, ""+ex.getMessage(), Toast.LENGTH_SHORT).show();
        }

        return 1;

    }

    //Table Recipe Type Insert Method
    public long insert_rec_type(Rec_Type rec_type)
    {
        SQLiteDatabase db ;
        try
        {
            db = getWritableDatabase();
            ContentValues cv = new ContentValues();
            cv.put(COL_RT_NAME,rec_type.getName());
            long row = db.insert(TABLE_REC_INGRD,null , cv);
            return row;

        }
        catch(Exception e)
        {
            Log.d(TAG, "insert_rec_type: "+e.getMessage());
        }
        return 1;
    }

    //Table Recipe Type Fetch Array Method
    public ArrayList<Rec_Type> fetch_rec_type(){

        SQLiteDatabase db ;
        ArrayList<Rec_Type> arrayList = new ArrayList<>();
        Rec_Type rec_type = null;
        try {

            db = getReadableDatabase();
            Cursor cursor = null;
            String query = "Select * from " + TABLE_REC_TYPE ;
            cursor = db.rawQuery(query, null);

            while(cursor.moveToNext()) {

                int rt_id= Integer.parseInt(cursor.getString(cursor.getColumnIndex(COL_RT_ID)));
                String rt_name = cursor.getString(cursor.getColumnIndex(COL_RT_NAME));

                Rec_Type recType=new Rec_Type(rt_id,rt_name);
                arrayList.add(rec_type);
            }
            return arrayList;
        }
        catch (Exception e)
        {
            Log.d(TAG, "fetch_rec_Ingrd: "+e.getMessage());
        }
        return arrayList;
    };

    //Table Recipe Type Fetch by ID Method
    public Rec_Type fetch_Rec_type_by_id(int id1)
    {
        SQLiteDatabase db ;
        ArrayList<Rec_Type> arrayList = new ArrayList<>();
        Rec_Type rec_type = null;
        try {

            db = getReadableDatabase();
            Cursor cursor = null;
            String query = "Select * from " + TABLE_REC_TYPE+ " where "+COL_RT_ID +" = "+id1;
            cursor = db.rawQuery(query, null);

            int id = Integer.parseInt(cursor.getString(cursor.getColumnIndex(COL_RT_ID)));
            String name = cursor.getString(cursor.getColumnIndex(COL_RT_NAME));

            return rec_type;
        }
        catch (Exception e)
        {
            Log.d(TAG, "fetch_Rec_type_by_id: "+e.getMessage());
        }
        return rec_type;
    }

    //Table RECIPE INGREDIENTS Update Method
    public int update_rec_type(Rec_Type rec_type)
    {
        SQLiteDatabase db;
        try {

            db = getWritableDatabase();
            ContentValues cv = new ContentValues();
            cv.put(COL_RT_NAME,rec_type.name);


            String where = COL_RI_ID +"=?";
            String[] whereArgs = new String[]{String.valueOf(rec_type.getId())};

            int a = db.update(TABLE_REC_TYPE,cv,where,whereArgs);
            return a;
        }
        catch(Exception e)
        {
            Log.d(TAG, "update_rec_type: "+e.getMessage());
        }
        return 1;
    }

    //Table RECIPE INGREDIENTS Delete Method
    public int delete_rec_type(int id_del) {

        SQLiteDatabase db ;
        try{
            db = getWritableDatabase();
            //"delete from User where id = 2"

            String where = COL_RT_ID + "=?";
            String[] whereArg = new String[]{String.valueOf(id_del)};

            int a = db.delete(TABLE_REC_TYPE,where,whereArg);
            return a;
        }
        catch (Exception e)
        {
            Log.d(TAG, "delete_rec_type: " + e.getMessage());
            // Toast.makeText(context, ""+ex.getMessage(), Toast.LENGTH_SHORT).show();
        }
        return 1;
    }
}
