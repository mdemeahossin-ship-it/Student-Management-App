package com.maruf.studentapp;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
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

public class Pdf_all_View_Adaptar extends RecyclerView.Adapter<Pdf_all_View_Adaptar.Pdf_all_view_holdar> {
    List<Pdf_all_view_model>pdf_all_view_modelList;
    Context context;

    public Pdf_all_View_Adaptar(List<Pdf_all_view_model> pdf_all_view_modelList, Context context) {
        this.pdf_all_view_modelList = pdf_all_view_modelList;
        this.context = context;
    }


    public class Pdf_all_view_holdar extends RecyclerView.ViewHolder {

        TextView tvTitle,tvid;
        ImageView deleted;
        MaterialCardView btnRead;
        public Pdf_all_view_holdar(@NonNull View itemView) {
            super(itemView);
            tvid = itemView.findViewById(R.id.tvid);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            deleted = itemView.findViewById(R.id.deleted);
            btnRead = itemView.findViewById(R.id.btnRead);
        }
    }

    @NonNull
    @Override
    public Pdf_all_view_holdar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View pdf_all_view = LayoutInflater.from(context).inflate(R.layout.pdf_all_view_item,parent,false);
        return new Pdf_all_view_holdar(pdf_all_view);
    }

    @Override
    public void onBindViewHolder(@NonNull Pdf_all_view_holdar holder, int position) {
        Pdf_all_view_model pdfAllViewModel = pdf_all_view_modelList.get(position);
        holder.tvid.setText(pdfAllViewModel.getId());
        holder.tvTitle.setText(pdfAllViewModel.getTitle());

        holder.btnRead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String pdfUrl = pdfAllViewModel.getFilePath();

                // যদি relative path হয়
                if (!pdfUrl.startsWith("http")) {
                    pdfUrl = "https://tayyabaworld.com/maruf/" + pdfUrl;
                }

                Intent intent = new Intent(context,Pdf_all_view_web_activity.class);
                intent.putExtra("pdf_url", pdfUrl);
                context.startActivity(intent);



            }
        });

        holder.deleted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String id = holder.tvid.getText().toString();

                new AlertDialog.Builder(context)
                        .setTitle("Delete Contact")
                        .setMessage("Are you sure you want to delete?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("Yes", (dialog, which) -> {

                            String delete_url = "https://tayyabaworld.com/maruf/pdf_deleted.php?id=" + id;

                            RequestQueue queue = Volley.newRequestQueue(context);

                            StringRequest request = new StringRequest(Request.Method.GET, delete_url,
                                    response -> {

                                        // 🔥 Remove item instantly from list
                                        int pos = holder.getAdapterPosition();
                                        if (pos != RecyclerView.NO_POSITION) {
                                            pdf_all_view_modelList.remove(pos);
                                            notifyItemRemoved(pos);
                                            notifyItemRangeChanged(pos, pdf_all_view_modelList.size());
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
        return pdf_all_view_modelList.size();
    }


}
