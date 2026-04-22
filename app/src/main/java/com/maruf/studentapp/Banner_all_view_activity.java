package com.maruf.studentapp;

import android.os.Bundle;
import android.widget.Toast;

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
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class Banner_all_view_activity extends AppCompatActivity {

    RecyclerView recyclerView;
    Banner_all_view_Adaptar adaptar;
    List<Banner_all_view_model> banner_all_view_modelList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_banner_all_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        banner_all_view_modelList = new ArrayList<>();
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(Banner_all_view_activity.this));
        adaptar = new Banner_all_view_Adaptar(banner_all_view_modelList, Banner_all_view_activity.this);
        recyclerView.setAdapter(adaptar);

        banner_code_lode();

    }

    private void banner_code_lode(){

        String banner_url ="https://tayyabaworld.com/maruf/get_banner.php";

        RequestQueue requestQueue = Volley.newRequestQueue(Banner_all_view_activity.this);
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, banner_url, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                banner_all_view_modelList.clear();
                try {
                    JSONArray jsonArray = jsonObject.getJSONArray("data");
                    for (int x = 0; x < jsonArray.length(); x++) {
                        JSONObject object = jsonArray.getJSONObject(x);
                        String id = object.getString("id");
                        String image = object.getString("image");
                        banner_all_view_modelList.add(new Banner_all_view_model(id,image));


                    }
                    adaptar.notifyDataSetChanged();
                } catch (JSONException e) {
                    e.printStackTrace();
                }


            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                Toast.makeText(Banner_all_view_activity.this, "Banner fetch failed", Toast.LENGTH_SHORT).show();
                volleyError.printStackTrace();

            }
        });

        requestQueue.add(jsonObjectRequest);



    }





}