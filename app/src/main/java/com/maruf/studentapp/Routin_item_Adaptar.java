package com.maruf.studentapp;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class Routin_item_Adaptar extends RecyclerView.Adapter<Routin_item_Adaptar.Routin_time_Holdar> {
 List<Routin_item_model>list;
 Context context;


    int[] colors = {
            Color.parseColor("#057CE0"),
            Color.parseColor("#FAEE76"),
            Color.parseColor("#17D5C4"),
            Color.parseColor("#972424"),
            Color.parseColor("#438A28"),
            Color.parseColor("#EFD079"),
            Color.parseColor("#FF9800"),
            Color.parseColor("#3F51B5"),
            Color.parseColor("#0D0D0D")
    };

    public Routin_item_Adaptar(List<Routin_item_model> list, Context context) {
        this.list = list;
        this.context = context;
    }

    public class Routin_time_Holdar extends RecyclerView.ViewHolder {

        TextView background_color_and_title,title_1,title_2,title_3;
        public Routin_time_Holdar(@NonNull View itemView) {
            super(itemView);

            background_color_and_title = itemView.findViewById(R.id.background_color_and_title);
            title_1 = itemView.findViewById(R.id.title_1);
            title_2 = itemView.findViewById(R.id.title_2);
            title_3 = itemView.findViewById(R.id.title_3);


        }
    }

    @NonNull
    @Override
    public Routin_time_Holdar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View routin_time_item = LayoutInflater.from(context).inflate(R.layout.routin_list_item,parent,false);
        return new Routin_time_Holdar(routin_time_item);
    }

    @Override
    public void onBindViewHolder(@NonNull Routin_time_Holdar holder, int position) {
        Routin_item_model routin_list = list.get(position);

        holder.background_color_and_title.setText(routin_list.getBackground_color_and_title());
        holder.title_1.setText(routin_list.getTitle_1());
        holder.title_2.setText(routin_list.getTitle_2());
        holder.title_3.setText(routin_list.getTitle_3());

        int color = colors[position % colors.length];
        holder.background_color_and_title.setBackgroundColor(color);






    }

    @Override
    public int getItemCount() {
        return list.size();
    }


}
