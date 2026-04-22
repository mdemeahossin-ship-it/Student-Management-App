package com.maruf.studentapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class Contact_Activity extends AppCompatActivity {

    RecyclerView recyclerView;
    Contact_Adaptar adaptar;
    List<Contact_Model>contact_modelList;

    String url = "https://tayyabaworld.com/maruf/get_contact.php";
    MaterialToolbar toolbar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_contact);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.setStatusBarColor(Color.parseColor("#057CE0"));
        }

        contact_modelList = new ArrayList<>();
        recyclerView = findViewById(R.id.recyclerView);
        toolbar = findViewById(R.id.toolbar);


        recyclerView.setLayoutManager(new LinearLayoutManager(Contact_Activity.this));
        adaptar = new Contact_Adaptar(contact_modelList,Contact_Activity.this);
        recyclerView.setAdapter(adaptar);


        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Contact_Activity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
            }
        });

        contact_deta_lode();


    }

    private void contact_deta_lode(){

        RequestQueue queue = Volley.newRequestQueue(Contact_Activity.this);

        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray jsonArray) {
                contact_modelList.clear();
                for (int x=0;x<jsonArray.length();x++) {
                    try {
                        JSONObject jsonObject = jsonArray.getJSONObject(x);
                        String Name = jsonObject.getString("Name");
                        String Phone = jsonObject.getString("Phone");
                        contact_modelList.add(new Contact_Model(Name,Phone));
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }

                }
                adaptar.notifyDataSetChanged();

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {

            }
        });

        queue.add(arrayRequest);



    }



}