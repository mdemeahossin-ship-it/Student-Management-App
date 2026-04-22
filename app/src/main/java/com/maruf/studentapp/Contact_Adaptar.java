package com.maruf.studentapp;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class Contact_Adaptar extends RecyclerView.Adapter<Contact_Adaptar.Contact_holdar> {

     List<Contact_Model>contact_modelList;
     Context context;


    public Contact_Adaptar(List<Contact_Model> contact_modelList, Context context) {
        this.contact_modelList = contact_modelList;
        this.context = context;
    }

    public class Contact_holdar extends RecyclerView.ViewHolder {
        TextView tvname,tvphone;
        MaterialCardView btnRead;
        public Contact_holdar(@NonNull View itemView) {
            super(itemView);
            tvname = itemView.findViewById(R.id.tvname);
            tvphone = itemView.findViewById(R.id.tvphone);
            btnRead = itemView.findViewById(R.id.btnRead);

        }
    }

    @NonNull
    @Override
    public Contact_holdar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View contact_item = LayoutInflater.from(context).inflate(R.layout.contact_item,parent,false);
        return new Contact_holdar(contact_item);
    }

    @Override
    public void onBindViewHolder(@NonNull Contact_holdar holder, int position) {
        Contact_Model model = contact_modelList.get(position);

        holder.tvname.setText(model.getName());
        holder.tvphone.setText(model.getPhone());


        holder.btnRead.setOnClickListener(v -> {
            String phone = model.getPhone();

            // নম্বরটি খালি কি না চেক করা
            if (phone != null && !phone.isEmpty()) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + phone));
                context.startActivity(intent);
            } else {
                // নম্বর না থাকলে মেসেজ দেখানো (Optional)
                 Toast.makeText(context, "নম্বর পাওয়া যায়নি", Toast.LENGTH_SHORT).show();
            }
        });


    }

    @Override
    public int getItemCount() {
        return contact_modelList.size();
    }


}
