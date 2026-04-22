package com.maruf.studentapp;

import static android.media.CamcorderProfile.get;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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

import java.util.List;

public class Routin_item_all_view_Adaptar extends RecyclerView.Adapter<Routin_item_all_view_Adaptar.Routin_item_all_view_Holdar> {

    List<Routin_item_all_view_Model>modelList;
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
    public Routin_item_all_view_Adaptar(List<Routin_item_all_view_Model> modelList, Context context) {
        this.modelList = modelList;
        this.context = context;
    }

    public class Routin_item_all_view_Holdar extends RecyclerView.ViewHolder {
        TextView background_color_and_title,title_1,title_2,title_3,id;
        ImageView deleted;

        public Routin_item_all_view_Holdar(@NonNull View itemView) {
            super(itemView);
            background_color_and_title = itemView.findViewById(R.id.background_color_and_title);
            title_1 = itemView.findViewById(R.id.title_1);
            title_2 = itemView.findViewById(R.id.title_2);
            title_3 = itemView.findViewById(R.id.title_3);
            id = itemView.findViewById(R.id.id);
            deleted = itemView.findViewById(R.id.deleted);



        }
    }

    @NonNull
    @Override
    public Routin_item_all_view_Holdar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View All_view_item = LayoutInflater.from(context).inflate(R.layout.routin_all_view_item,parent,false);
        return new Routin_item_all_view_Holdar(All_view_item);
    }

    @Override
    public void onBindViewHolder(@NonNull Routin_item_all_view_Holdar holder, int position) {

        Routin_item_all_view_Model routin_list =modelList.get(position);

        holder.background_color_and_title.setText(routin_list.getBackground_COLOR_and_title());
        holder.title_1.setText(routin_list.getTItle_1());
        holder.title_2.setText(routin_list.getTItle_2());
        holder.title_3.setText(routin_list.getTItle_3());

        int color = colors[position % colors.length];
        holder.background_color_and_title.setBackgroundColor(color);

        holder.deleted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String id = holder.id.getText().toString();

                new AlertDialog.Builder(context)
                        .setTitle("Delete Contact")
                        .setMessage("Are you sure you want to delete?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("Yes", (dialog, which) -> {

                            String delete_url = "https://tayyabaworld.com/maruf/Routin_All_item_deleted.php?id=" + id;

                            RequestQueue queue = Volley.newRequestQueue(context);

                            StringRequest request = new StringRequest(Request.Method.GET, delete_url,
                                    response -> {

                                        // 🔥 Remove item instantly from list
                                        int pos = holder.getAdapterPosition();
                                        if (pos != RecyclerView.NO_POSITION) {
                                            modelList.remove(pos);
                                            notifyItemRemoved(pos);
                                            notifyItemRangeChanged(pos, modelList.size());
                                        }

                                        // ছোট toast
                                        Toast.makeText(context, "Deleted সফল হয়েছে", Toast.LENGTH_SHORT).show();

                                    },
                                    error -> {
                                        Toast.makeText(context, "Delete Failed!", Toast.LENGTH_SHORT).show();
                                    });

                            queue.add(request);

                        })
                        .setNegativeButton("No", (dialog, which) -> {
                            dialog.dismiss();
                        })
                        .show();

            }
        });


    }

    @Override
    public int getItemCount() {
        return modelList.size();
    }

}
