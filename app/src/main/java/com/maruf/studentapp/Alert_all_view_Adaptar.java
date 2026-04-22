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

import java.util.List;

public class Alert_all_view_Adaptar extends RecyclerView.Adapter<Alert_all_view_Adaptar.Alert_all_view_holdar> {

    List<Alert_all_view_model>all_view_modelList;
    Context context;

    public Alert_all_view_Adaptar(List<Alert_all_view_model> all_view_modelList, Context context) {
        this.all_view_modelList = all_view_modelList;
        this.context = context;
    }

    public class Alert_all_view_holdar extends RecyclerView.ViewHolder {
        TextView tvid,tv_Title,tv_Description;
        ImageView bnt_deleted;

        public Alert_all_view_holdar(@NonNull View itemView) {
            super(itemView);
            tvid = itemView.findViewById(R.id.tvid);
            tv_Title = itemView.findViewById(R.id.tvTitle);
            tv_Description = itemView.findViewById(R.id.tv_description);
            bnt_deleted = itemView.findViewById(R.id.bnt_deleted);

        }
    }
    @NonNull
    @Override
    public Alert_all_view_holdar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View alert_all_view_item = LayoutInflater.from(context).inflate(R.layout.alert_all_view_item,parent,false);
        return new Alert_all_view_holdar(alert_all_view_item);
    }

    @Override
    public void onBindViewHolder(@NonNull Alert_all_view_holdar holder, int position) {
        Alert_all_view_model model = all_view_modelList.get(position);
        holder.tvid.setText(model.getTv_ID());
        holder.tv_Title.setText(model.getTv_Title());
        holder.tv_Description.setText(model.getTv_Description());

        holder.bnt_deleted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String id = holder.tvid.getText().toString();

                new AlertDialog.Builder(context)
                        .setTitle("Delete Contact")
                        .setMessage("Are you sure you want to delete?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("Yes", (dialog, which) -> {

                            String delete_url = "https://tayyabaworld.com/maruf/alert_deleted.php?id=" + id;

                            RequestQueue queue = Volley.newRequestQueue(context);

                            StringRequest request = new StringRequest(Request.Method.GET, delete_url,
                                    response -> {

                                        // 🔥 Remove item instantly from list
                                        int pos = holder.getAdapterPosition();
                                        if (pos != RecyclerView.NO_POSITION) {
                                            all_view_modelList.remove(pos);
                                            notifyItemRemoved(pos);
                                            notifyItemRangeChanged(pos, all_view_modelList.size());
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
        return all_view_modelList.size();
    }


}
