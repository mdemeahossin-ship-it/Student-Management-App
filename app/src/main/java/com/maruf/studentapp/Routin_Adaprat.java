package com.maruf.studentapp;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class Routin_Adaprat extends RecyclerView.Adapter<Routin_Adaprat.Routin_Holdar> {

    List<Routin_model_class>routin_model_classList;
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


    public Routin_Adaprat(List<Routin_model_class> routin_model_classList, Context context) {
        this.routin_model_classList = routin_model_classList;
        this.context = context;
    }

    public class Routin_Holdar extends RecyclerView.ViewHolder{
        TextView background_color,tvTitle,tvtime;
        MaterialCardView btnRead;
        public Routin_Holdar(@NonNull View itemView) {
            super(itemView);

            background_color = itemView.findViewById(R.id.background_color);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvtime = itemView.findViewById(R.id.tvtime);
            btnRead = itemView.findViewById(R.id.btnRead);

        }
    }

    @NonNull
    @Override
    public Routin_Holdar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View routin_item = LayoutInflater.from(context).inflate(R.layout.routin_class_item,parent,false);
        return new Routin_Holdar(routin_item);
    }

    @Override
    public void onBindViewHolder(@NonNull Routin_Holdar holder, int position) {
        Routin_model_class item = routin_model_classList.get(position);
        holder.tvTitle.setText(item.getTitle());
        holder.tvtime.setText(item.getTime());
        int color = colors[position % colors.length];
        holder.background_color.setBackgroundColor(color);

        holder.btnRead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, Routin_Activity.class);
                context.startActivity(intent);
            }
        });



    }

    @Override
    public int getItemCount() {
        return routin_model_classList.size();
    }


}
