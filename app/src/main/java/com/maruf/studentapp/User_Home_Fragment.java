package com.maruf.studentapp;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.card.MaterialCardView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;


public class User_Home_Fragment extends Fragment {



    RecyclerView recyclerView;
    MaterialCardView BtnMCQ,Btn_Result,Btn_Contact;

    Aleat_Adaptar adaptar;

    List<Aleat_Model_class>aleat_model_classList;



    /// ===== banner image=====///
    ViewPager2 bannerSlider;
    List<Banner_Model> banner_modelList;
    Banner_Adaptar bannerAdaptar;

    private SwipeRefreshLayout swipeRefreshLayout;

    LottieAnimationView noInternetAnimation;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState) {
        View user_home_fragment = inflater.inflate(R.layout.fragment_home__user, container, false);

        aleat_model_classList = new ArrayList<>();
        banner_modelList = new ArrayList<>();


        recyclerView = user_home_fragment.findViewById(R.id.recyclerView);
        BtnMCQ = user_home_fragment.findViewById(R.id.BtnMCQ);
        Btn_Result = user_home_fragment.findViewById(R.id.Btn_Result);
        Btn_Contact = user_home_fragment.findViewById(R.id.Btn_Contact);
        bannerSlider = user_home_fragment.findViewById(R.id.bannerSlider);
        swipeRefreshLayout =user_home_fragment.findViewById(R.id.swipeRefreshLayout);
        noInternetAnimation =user_home_fragment.findViewById(R.id.noInternetAnimation);


        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        adaptar = new Aleat_Adaptar(aleat_model_classList, getActivity());
        recyclerView.setAdapter(adaptar);



      /// banner adaptar///
            bannerAdaptar = new Banner_Adaptar(banner_modelList,getActivity());
            bannerSlider.setAdapter(bannerAdaptar);



        swipeRefreshLayout.setColorSchemeColors(Color.parseColor("#D12053")); // বিকাশের গোলাপী কালার

        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                // ১. সার্ভার থেকে নতুন ডাটা লোড করার ফাংশনগুলো কল করুন
                Data_show_lode();      // আপনার নোটিশ বা লিস্ট আপডেট করবে
                banner_code_lode();    // আপনার ব্যানার ইমেজ আপডেট করবে

                // ২. ১ থেকে ৩.৪ সেকেন্ডের একটি রিয়েলিস্টিক ডিলে (বিকাশ অ্যাপের মতো)
                Random random = new Random();
                int minTime = 1000; // ১ সেকেন্ড
                int maxTime = 3000; // ৩.৪ সেকেন্ড
                int totalRefreshTime = random.nextInt((maxTime - minTime) + 1) + minTime;

                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        swipeRefreshLayout.setRefreshing(false);

                    }
                }, totalRefreshTime);
            }
        });

        Data_show_lode();
        buttom_item_class();
         banner_code_lode();

        return user_home_fragment;
    }

    /// ====----------- Aleat Notice code ------------====///
    String url = "https://tayyabaworld.com/maruf/data_show.php";

    private void Data_show_lode() {

        RequestQueue queue = Volley.newRequestQueue(getActivity());

        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray jsonArray) {
                aleat_model_classList.clear();
                try {
                    for (int x = 0; x < jsonArray.length(); x++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(x);
                        String title = jsonObject.getString("Title");
                        String description = jsonObject.getString("Description");
                        aleat_model_classList.add(new Aleat_Model_class(title, description));
                    }
                    adaptar.notifyDataSetChanged();
                } catch (JSONException e) {
                    e.printStackTrace();
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {

            }
        });
        queue.add(arrayRequest);

    }
    /// ====-----------------------====///


    private void buttom_item_class(){
        BtnMCQ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), MCQ_Activity.class));
            }
        });

        Btn_Result.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), Result_Activity.class));
            }
        });

        Btn_Contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(),Contact_Activity.class));
            }
        });






    }


    private void banner_code_lode(){

        String banner_url ="https://tayyabaworld.com/maruf/get_banner.php";

        RequestQueue requestQueue = Volley.newRequestQueue(getActivity());
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, banner_url, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                try {
                    banner_modelList.clear();
                    JSONArray jsonArray = jsonObject.getJSONArray("data");
                    for (int x = 0; x < jsonArray.length(); x++) {
                        JSONObject obj = jsonArray.getJSONObject(x);
                        banner_modelList.add(new Banner_Model(obj.getString("image")));
                    }
                    bannerAdaptar.notifyDataSetChanged();
                } catch (JSONException e) {
                    e.printStackTrace();
                }


            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                Toast.makeText(getActivity(), "Banner fetch failed", Toast.LENGTH_SHORT).show();
                volleyError.printStackTrace();

            }
        });

        requestQueue.add(jsonObjectRequest);



    }




}