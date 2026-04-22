package com.maruf.studentapp;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Contact_all_view_activity extends AppCompatActivity {

    RecyclerView recyclerView;
    Contact_all_view_Adaptar adaptar;
    List<Contact_all_view_Model>modelList;

    private SwipeRefreshLayout swipeRefreshLayout;

    String url = "https://tayyabaworld.com/maruf/get_contact.php";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_contact_all_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        modelList = new ArrayList<>();

        recyclerView = findViewById(R.id.recyclerView);
        swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout);

        recyclerView.setLayoutManager(new LinearLayoutManager(Contact_all_view_activity.this));
        adaptar = new Contact_all_view_Adaptar(modelList,Contact_all_view_activity.this);
        recyclerView.setAdapter(adaptar);




        swipeRefreshLayout.setColorSchemeColors(Color.parseColor("#D12053")); // বিকাশের গোলাপী কালার

        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                contact_deta_lode();

                // ২. ১ থেকে ৩.৪ সেকেন্ডের একটি রিয়েলিস্টিক ডিলে (বিকাশ অ্যাপের মতো)
                Random random = new Random();
                int minTime = 1000; // ১ সেকেন্ড
                int maxTime = 3400; // ৩.৪ সেকেন্ড
                int totalRefreshTime = random.nextInt((maxTime - minTime) + 1) + minTime;

                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        swipeRefreshLayout.setRefreshing(false);

                    }
                }, totalRefreshTime);
            }
        });

        contact_deta_lode();


    }

    private void contact_deta_lode(){

        RequestQueue queue = Volley.newRequestQueue(Contact_all_view_activity.this);

        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray jsonArray) {
                modelList.clear();
                for (int x=0;x<jsonArray.length();x++) {
                    try {
                        JSONObject jsonObject = jsonArray.getJSONObject(x);
                        String id = jsonObject.getString("id");
                        String Name = jsonObject.getString("Name");
                        String Phone = jsonObject.getString("Phone");
                        modelList.add(new Contact_all_view_Model(id,Name,Phone));
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }

                }
                adaptar.notifyDataSetChanged();
                swipeRefreshLayout.setRefreshing(false); // stop loading


            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {

            }
        });

        queue.add(arrayRequest);



    }



}