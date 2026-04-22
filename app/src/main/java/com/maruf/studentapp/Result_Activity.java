package com.maruf.studentapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.JsonRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

public class Result_Activity extends AppCompatActivity {
    GridView  result_item_view;
    ArrayList<HashMap<String,String> >arrayList= new ArrayList<>();
    HashMap<String,String> hashMap;
    Grid_class_item gridclassItem;

    MaterialToolbar toolbar;

    String url="https://tayyabaworld.com/maruf/result_class.json";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.setStatusBarColor(Color.parseColor("#057CE0"));
        }

        result_item_view = findViewById(R.id.result_item_view);
        toolbar = findViewById(R.id.toolbar);
        gridclassItem = new Grid_class_item();
        result_item_view.setAdapter(gridclassItem);


        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Result_Activity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
            }
        });

        class_deta();



    }
    private class Grid_class_item extends BaseAdapter{

        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int i) {
            return null;
        }

        @Override
        public long getItemId(int i) {
            return 0;
        }

        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {
            LayoutInflater layoutInflater = getLayoutInflater();
            View grid_item = layoutInflater.inflate(R.layout.result_item_view,viewGroup,false);
            ImageView class_item = grid_item.findViewById(R.id.class_item);

            HashMap<String,String>hashMap1 = arrayList.get(i);
            String image_url = hashMap1.get("image_url");


            Glide
                    .with(Result_Activity.this)
                    .load(image_url)
                    .placeholder(R.drawable.ic_launcher_background)
                    .into(class_item);



            return grid_item;
        }



    }
    private void class_deta(){

        RequestQueue queue = Volley.newRequestQueue(Result_Activity.this);
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                arrayList.clear();
                try {
                    JSONArray jsonArray = jsonObject.getJSONArray("class");
                    for (int x=0; x<jsonArray.length();x++){
                        JSONObject jsonObject1= jsonArray.getJSONObject(x);
                        String image_url = jsonObject1.getString("image_url");

                        hashMap =new HashMap<>();
                        hashMap.put("image_url",image_url);
                        arrayList.add(hashMap);

                    }

                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                gridclassItem.notifyDataSetChanged();

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {

            }
        });
        queue.add(jsonObjectRequest);

    }



}