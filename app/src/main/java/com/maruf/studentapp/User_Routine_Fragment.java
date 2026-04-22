package com.maruf.studentapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class User_Routine_Fragment extends Fragment {
    RecyclerView recyclerView;
    MaterialToolbar toolbar;

    List<Routin_model_class>routin_model_classList;
    Routin_Adaprat adaprat;
    private SwipeRefreshLayout swipeRefreshLayout;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState) {
        View user_routine_fragment =  inflater.inflate(R.layout.fragment_routine__user, container, false);
        routin_model_classList = new ArrayList<>();

        recyclerView = user_routine_fragment.findViewById(R.id.recyclerView);
        toolbar = user_routine_fragment.findViewById(R.id.toolbar);
        swipeRefreshLayout =user_routine_fragment.findViewById(R.id.swipeRefreshLayout);

        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        adaprat = new Routin_Adaprat(routin_model_classList,getActivity());
        recyclerView.setAdapter(adaprat);



        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (getActivity() != null) {
                    BottomNavigationView bottomNavigationView = getActivity().findViewById(R.id.bottom_navigation);

                    bottomNavigationView.setSelectedItemId(R.id.home);
                }
            }
        });


        swipeRefreshLayout.setColorSchemeColors(Color.parseColor("#D12053")); // বিকাশের গোলাপী কালার

        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                Routin_item_lode();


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

        Routin_item_lode();

        return user_routine_fragment;
    }

    private void Routin_item_lode(){

        String url = "https://tayyabaworld.com/maruf/get_routin_category.php";

        RequestQueue queue = Volley.newRequestQueue(getActivity());

        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray jsonArray) {
                routin_model_classList.clear();

                for (int x=0;x<jsonArray.length();x++) {
                    try {
                        JSONObject jsonObject = jsonArray.getJSONObject(x);
                        String title = jsonObject.getString("title");
                        String time = jsonObject.getString("time");
                        routin_model_classList.add(new Routin_model_class(title,time));

                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
                adaprat.notifyDataSetChanged();

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {

            }
        });

        queue.add(arrayRequest);


    }

}