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

public class Contact_all_view_Adaptar extends RecyclerView.Adapter<Contact_all_view_Adaptar.Contact_all_view_holdar> {

    List<Contact_all_view_Model>modelList;
    Context context;

    public Contact_all_view_Adaptar(List<Contact_all_view_Model> modelList, Context context) {
        this.modelList = modelList;
        this.context = context;
    }

    public class Contact_all_view_holdar extends RecyclerView.ViewHolder {
        TextView tvid,tvname,tvphone;
        ImageView img_deleted;
        public Contact_all_view_holdar(@NonNull View itemView) {
            super(itemView);
            tvid = itemView.findViewById(R.id.tvid);
            tvname = itemView.findViewById(R.id.tvname);
            tvphone = itemView.findViewById(R.id.tvphone);
            img_deleted = itemView.findViewById(R.id.img_deleted);
        }
    }

    @NonNull
    @Override
    public Contact_all_view_holdar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View contact_all_item = LayoutInflater.from(context).inflate(R.layout.contact_view_all_item,parent,false);
        return new Contact_all_view_holdar(contact_all_item) ;
    }

    @Override
    public void onBindViewHolder(@NonNull Contact_all_view_holdar holder, int position) {
        Contact_all_view_Model item = modelList.get(position);

        holder.tvid.setText(item.getId());
        holder.tvname.setText(item.getName());
        holder.tvphone.setText(item.getPhone());

        holder.img_deleted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String id = holder.tvid.getText().toString();

                new AlertDialog.Builder(context)
                        .setTitle("Delete Contact")
                        .setMessage("Are you sure you want to delete?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("Yes", (dialog, which) -> {

                            String delete_url = "https://tayyabaworld.com/maruf/contact_deleted.php?id=" + id;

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
