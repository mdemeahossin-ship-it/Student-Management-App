package com.maruf.studentapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;

import java.util.List;

public class Aleat_Adaptar extends RecyclerView.Adapter<Aleat_Adaptar.Aleat_holdar> {

    List<Aleat_Model_class>aleat_model_classList;
    Context context;

    public Aleat_Adaptar(List<Aleat_Model_class> aleat_model_classList, Context context) {
        this.aleat_model_classList = aleat_model_classList;
        this.context = context;
    }

    public class Aleat_holdar extends RecyclerView.ViewHolder {
        TextView tv_Title,tv_Description;
        ImageView bnt_deleted;
        public Aleat_holdar(@NonNull View itemView) {
            super(itemView);
            tv_Title = itemView.findViewById(R.id.tvTitle);
            tv_Description = itemView.findViewById(R.id.tv_description);
            bnt_deleted = itemView.findViewById(R.id.bnt_deleted);


        }
    }

    @NonNull
    @Override
    public Aleat_holdar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View aleat_item = LayoutInflater.from(context).inflate(R.layout.home_alert_item,parent,false);

        return new Aleat_holdar(aleat_item);
    }

    @Override
    public void onBindViewHolder(@NonNull Aleat_holdar holder, int position) {
        Aleat_Model_class list =aleat_model_classList.get(position);
        holder.tv_Title.setText(list.getTv_Title());
        holder.tv_Description.setText(list.getTv_Description());



    }

    @Override
    public int getItemCount() {
        return aleat_model_classList.size();
    }


}
