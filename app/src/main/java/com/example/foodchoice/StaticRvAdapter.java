package com.example.foodchoice;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class StaticRvAdapter extends RecyclerView.Adapter<StaticRvAdapter.StaticRVViewHolder>{

    private ArrayList<StaticRvModel> items;
    int row_index = -1;

    public StaticRvAdapter(ArrayList<StaticRvModel> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public StaticRVViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.static_rv_item,parent,false);
StaticRVViewHolder staticRVViewHolder = new StaticRVViewHolder(view);
return staticRVViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull StaticRVViewHolder holder, final int position) {
StaticRvModel currentItem = items.get(position);
holder.imageview.setImageResource(currentItem.getImage());
holder.textview.setText(currentItem.getText());

holder.linearLayout.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {
    row_index = position;
    notifyDataSetChanged();
    }
});

    if(row_index == position){
    holder.linearLayout.setBackgroundResource(R.drawable.static_rv_selected_bg);
    }
    else{
        holder.linearLayout.setBackgroundResource(R.drawable.static_rv_bg);
    }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class StaticRVViewHolder extends RecyclerView.ViewHolder{

    TextView textview;
    ImageView imageview;
    LinearLayout linearLayout;

    public StaticRVViewHolder(@NonNull View itemView) {
        super(itemView);
        imageview = itemView.findViewById(R.id.rv_img);
        textview = itemView.findViewById(R.id.rv_text);
        linearLayout = itemView.findViewById(R.id.linear_layout);

    }
}



}
