package com.maruf.studentapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class Banner_Adaptar extends RecyclerView.Adapter<Banner_Adaptar.Banner_holdar> {
    List<Banner_Model>banner_modelList;
    Context context;

    public Banner_Adaptar(List<Banner_Model> banner_modelList, Context context) {
        this.banner_modelList = banner_modelList;
        this.context = context;
    }


    public class Banner_holdar extends RecyclerView.ViewHolder {
        ImageView bannerImage;
        public Banner_holdar(@NonNull View itemView) {
            super(itemView);
            bannerImage = itemView.findViewById(R.id.bannerImage);
        }
    }

    @NonNull
    @Override
    public Banner_holdar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View banner_item = LayoutInflater.from(context).inflate(R.layout.banner_item,parent,false);

        return new Banner_holdar(banner_item);
    }

    @Override
    public void onBindViewHolder(@NonNull Banner_holdar holder, int position) {
        Banner_Model banner_model = banner_modelList.get(position);

        Glide
                .with(context)
                .load(banner_model.getImage_url())
                .centerCrop()
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.bannerImage);

    }

    @Override
    public int getItemCount() {
        return banner_modelList.size();
    }


}
