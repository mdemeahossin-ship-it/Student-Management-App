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

public class Routin_item_all_view_activity extends AppCompatActivity {


    RecyclerView recyclerView;
    Routin_item_all_view_Adaptar adaptar;
    List<Routin_item_all_view_Model>list;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_routin_item_all_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        list = new ArrayList<>();

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(Routin_item_all_view_activity.this));

        adaptar = new Routin_item_all_view_Adaptar(list, Routin_item_all_view_activity.this);
        recyclerView.setAdapter(adaptar);

        routin_time_item_lode();

    }

    private void routin_time_item_lode(){
        String url = "https://tayyabaworld.com/maruf/get_routin.php";

        RequestQueue queue = Volley.newRequestQueue(Routin_item_all_view_activity.this);

        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray jsonArray) {
                list.clear();

                for (int x=0;x<jsonArray.length();x++){
                    try {
                        JSONObject jsonObject = jsonArray.getJSONObject(x);
                        String id = jsonObject.getString("id");
                        String day = jsonObject.getString("day");
                        String title_1 = jsonObject.getString("title_1");
                        String title_2 = jsonObject.getString("title_2");
                        String title_3 = jsonObject.getString("title_3");
                        list.add(new Routin_item_all_view_Model(day,id,title_1,title_2,title_3));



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