package com.maruf.studentapp;

import android.app.AlertDialog;
import android.content.Context;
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
import com.bumptech.glide.Glide;

import java.util.List;

public class Banner_all_view_Adaptar extends RecyclerView.Adapter<Banner_all_view_Adaptar.Banner_all_view_holdar> {

    List<Banner_all_view_model>banner_all_view_modelList;
    Context context;

    public Banner_all_view_Adaptar(List<Banner_all_view_model> banner_all_view_modelList, Context context) {
        this.banner_all_view_modelList = banner_all_view_modelList;
        this.context = context;
    }

    public class Banner_all_view_holdar extends RecyclerView.ViewHolder {
        TextView tvid;
        ImageView bannerImage,deleted;

        public Banner_all_view_holdar(@NonNull View itemView) {
            super(itemView);
            tvid = itemView.findViewById(R.id.tvid);
            bannerImage = itemView.findViewById(R.id.bannerImage);
            deleted = itemView.findViewById(R.id.deleted);


        }
    }

    @NonNull
    @Override
    public Banner_all_view_holdar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View banner_all_view = LayoutInflater.from(context).inflate(R.layout.banner_all_view_item,parent,false);
        return new Banner_all_view_holdar(banner_all_view);
    }

    @Override
    public void onBindViewHolder(@NonNull Banner_all_view_holdar holder, int position) {
        Banner_all_view_model banner_all_view_model = banner_all_view_modelList.get(position);
        holder.tvid.setText(banner_all_view_model.getId());
        Glide
                .with(context)
                .load(banner_all_view_model.getImage_url())
                .centerCrop()
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.bannerImage);


        holder.deleted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                String id = holder.tvid.getText().toString();


                new AlertDialog.Builder(context)
                        .setTitle("Delete Contact")
                        .setMessage("Are you sure you want to delete?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("Yes", (dialog, which) -> {

                            String delete_url = "https://tayyabaworld.com/maruf/banner_deleted.php?id=" + id;

                            RequestQueue queue = Volley.newRequestQueue(context);

                            StringRequest request = new StringRequest(Request.Method.GET, delete_url,
                                    response -> {

                                        // 🔥 Remove item instantly from list
                                        int pos = holder.getAdapterPosition();
                                        if (pos != RecyclerView.NO_POSITION) {
                                            banner_all_view_modelList.remove(pos);
                                            notifyItemRemoved(pos);
                                            notifyItemRangeChanged(pos, banner_all_view_modelList.size());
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
        return banner_all_view_modelList.size();
    }


}
