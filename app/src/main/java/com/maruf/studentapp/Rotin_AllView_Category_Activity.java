package com.maruf.studentapp;

import android.os.Bundle;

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

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class Rotin_AllView_Category_Activity extends AppCompatActivity {
    RecyclerView recyclerView;
    Routin_category_Adaptar adaptar;
    List<Routin_category_Model>modelList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_all_view_category_routin);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        modelList = new ArrayList<>();
        recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(Rotin_AllView_Category_Activity.this));
        adaptar = new Routin_category_Adaptar(modelList,Rotin_AllView_Category_Activity.this);
        recyclerView.setAdapter(adaptar);


        Routin_item_lode();


    }

    private void Routin_item_lode(){

        String url = "https://tayyabaworld.com/maruf/get_routin_category.php";

        RequestQueue queue = Volley.newRequestQueue(Rotin_AllView_Category_Activity.this);

        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray jsonArray) {
                modelList.clear();

                for (int x=0;x<jsonArray.length();x++) {
                    try {
                        JSONObject jsonObject = jsonArray.getJSONObject(x);
                        String id = jsonObject.getString("id");
                        String title = jsonObject.getString("title");
                        String time = jsonObject.getString("time");
                        modelList.add(new Routin_category_Model(id,title,time));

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