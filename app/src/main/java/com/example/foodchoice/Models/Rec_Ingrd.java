package com.example.foodchoice.Models;

public class Rec_Ingrd {

    public int id;
    public String ri_name;
    public String ri_ingrd;
    public  String ri_recipe;
    public  int rtf_id;
    public  byte[] ri_picture;




    public Rec_Ingrd(int i, String ri_name, String ri_ingrd, String recipe, int id, String ri_pic) {
        this.id = id;
    }




    public int getId() {
        return id;
    }

    public String getRi_name() {
        return ri_name;
    }

    public String getRi_ingrd() { return ri_ingrd; }

    public String getRi_recipe() {
        return ri_recipe;
    }

    public int getRtf_id() {
        return rtf_id;
    }

    public byte[] getRi_picture() {
        return ri_picture;
    }

    public Rec_Ingrd(String ri_name, String ri_ingrd,String ri_recipe, int rtf_id, byte[] ri_picture) {
        this.ri_name = ri_name;
        this.ri_ingrd = ri_ingrd;
        this.ri_recipe = ri_recipe;
        this.rtf_id = rtf_id;
        this.ri_picture = ri_picture;
    }

    public Rec_Ingrd(int id, String ri_name,String ri_ingrd, String ri_recipe, int rtf_id, byte[] ri_picture) {
        this.id = id;
        this.ri_name = ri_name;
        this.ri_ingrd = ri_ingrd;
        this.ri_recipe = ri_recipe;
        this.rtf_id = rtf_id;
        this.ri_picture = ri_picture;
    }
}
