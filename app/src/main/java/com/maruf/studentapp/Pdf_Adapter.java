package com.maruf.studentapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class Pdf_Adapter extends RecyclerView.Adapter<Pdf_Adapter.Pdf_Holdar> {

    List<Pdf_Model_class>pdf_model_classList;
    Context context;

    public Pdf_Adapter(List<Pdf_Model_class> pdf_model_classList, Context context) {
        this.pdf_model_classList = pdf_model_classList;
        this.context = context;
    }

    public class Pdf_Holdar extends RecyclerView.ViewHolder {
        TextView tvTitle;
        MaterialCardView btnRead;
        public Pdf_Holdar(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            btnRead = itemView.findViewById(R.id.btnRead);
        }
    }

    @NonNull
    @Override
    public Pdf_Holdar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View pdf_item = LayoutInflater.from(context).inflate(R.layout.pdf_item,parent,false);
        return new Pdf_Holdar(pdf_item);
    }

    @Override
    public void onBindViewHolder(@NonNull Pdf_Holdar holder, int position) {
        Pdf_Model_class pdf = pdf_model_classList.get(position);
        holder.tvTitle.setText(pdf.getTitle());
        holder.btnRead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String pdfUrl = pdf.getFilePath();

                // যদি relative path হয়
                if (!pdfUrl.startsWith("http")) {
                    pdfUrl = "https://tayyabaworld.com/maruf/" + pdfUrl;
                }

                Intent intent = new Intent(context, PDFViewActivity.class);
                intent.putExtra("pdf_url", pdfUrl);
                context.startActivity(intent);



            }
        });


    }

    @Override
    public int getItemCount() {
        return pdf_model_classList.size();
    }


}
