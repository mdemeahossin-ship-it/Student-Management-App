package com.maruf.studentapp;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class Routin_category_Adaptar extends RecyclerView.Adapter<Routin_category_Adaptar.Routin_catagory_holdar> {

    List<Routin_category_Model>modelList;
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

    public Routin_category_Adaptar(List<Routin_category_Model> modelList, Context context) {
        this.modelList = modelList;
        this.context = context;
    }



    public class Routin_catagory_holdar extends RecyclerView.ViewHolder {
        TextView background_color,tvTitle,tvtime,tvid;
        ImageView img_deleted;
        MaterialCardView btnRead;

        public Routin_catagory_holdar(@NonNull View itemView) {
            super(itemView);
            background_color = itemView.findViewById(R.id.background_color);
            tvid = itemView.findViewById(R.id.tvid);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvtime = itemView.findViewById(R.id.tvtime);
            img_deleted = itemView.findViewById(R.id.img_deleted);
            btnRead = itemView.findViewById(R.id.btnRead);
        }
    }

    @NonNull
    @Override
    public Routin_catagory_holdar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View category_item = LayoutInflater.from(context).inflate(R.layout.routin_all_catagory_item,parent,false);
        return new Routin_catagory_holdar(category_item);
    }

    @Override
    public void onBindViewHolder(@NonNull Routin_catagory_holdar holder, int position) {
        Routin_category_Model item = modelList.get(position);
        holder.tvid.setText(item.getTvid());
        holder.tvTitle.setText(item.getTvTITLE());
        holder.tvtime.setText(item.getTvtime());
        int color = colors[position % colors.length];
        holder.background_color.setBackgroundColor(color);


        holder.img_deleted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String id = holder.tvid.getText().toString();

                new AlertDialog.Builder(context)
                        .setTitle("Delete Category")
                        .setMessage("Are you sure you want to delete?")
                        .setIcon(android.R.drawable.ic_dialog_alert)

                        .setPositiveButton("Yes", (dialog, which) -> {

                            String delete_url = "https://tayyabaworld.com/maruf/routin_deleted_category.php?id=" + id;

                            RequestQueue queue = Volley.newRequestQueue(context);

                            StringRequest request = new StringRequest(Request.Method.GET, delete_url,
                                    response -> {

                                        int pos = holder.getAdapterPosition();
                                        if (pos != RecyclerView.NO_POSITION) {
                                            modelList.remove(pos);
                                            notifyItemRemoved(pos);
                                            notifyItemRangeChanged(pos, modelList.size());
                                        }

                                        Toast.makeText(context, "Deleted সফল হয়েছে", Toast.LENGTH_SHORT).show();

                                    },
                                    error -> {
                                        Toast.makeText(context, "Delete Failed!", Toast.LENGTH_SHORT).show();
                                    });

                            queue.add(request);

                        })

                        .setNegativeButton("No", (dialog, which) -> dialog.dismiss())

                        .show();

            }
        });



    }

    @Override
    public int getItemCount() {
        return modelList.size();
    }


}
