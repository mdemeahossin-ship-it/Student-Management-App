package com.maruf.studentapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

public class Admim_contact_activity extends AppCompatActivity {

    EditText etname,etphone;
    Button btnUpload,btn_save_all_date;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admim_contact);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etname = findViewById(R.id.etname);
        etphone = findViewById(R.id.etphone);
        btnUpload = findViewById(R.id.btnUpload);
        btn_save_all_date = findViewById(R.id.btn_save_all_date);


        btnUpload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Inset_code();
            }
        });

        btn_save_all_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Admim_contact_activity.this, Contact_all_view_activity.class));

            }
        });



    }


    private void Inset_code(){

        String name = etname.getText().toString().trim();
        String phone = etphone.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty()){
            Toast.makeText(Admim_contact_activity.this,"Please enter Name and Phone Number ",Toast.LENGTH_SHORT).show();
            return;
        }
        String url = "https://tayyabaworld.com/maruf/contact_insert.php?n=" + name + "&p=" + phone;



        RequestQueue queue = Volley.newRequestQueue(Admim_contact_activity.this);
        StringRequest request = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String s) {


                Toast.makeText(Admim_contact_activity.this,s,Toast.LENGTH_SHORT).show();

                etname.setText("");
                etphone.setText("");


            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {

            }
        });
        queue.add(request);





    }
}