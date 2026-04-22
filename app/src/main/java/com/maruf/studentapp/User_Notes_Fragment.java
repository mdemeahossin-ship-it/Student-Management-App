package com.maruf.studentapp;

import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.Toast;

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
import java.util.Random;


public class User_Notes_Fragment extends Fragment {
    Spinner spCategory;
    RecyclerView recyclerView;
    Pdf_Adapter adapter;
    ArrayList<Pdf_Model_class> pdf_model_classArrayList = new ArrayList<>();
    MaterialToolbar toolbar;
    private SwipeRefreshLayout swipeRefreshLayout;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState) {
        View user_notes_fragment = inflater.inflate(R.layout.fragment_notes__user, container, false);



        spCategory = user_notes_fragment.findViewById(R.id.spCategory);
        recyclerView =user_notes_fragment.findViewById(R.id.recyclerView);
        toolbar = user_notes_fragment.findViewById(R.id.toolbar);
        swipeRefreshLayout =user_notes_fragment.findViewById(R.id.swipeRefreshLayout);


        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        adapter = new Pdf_Adapter(pdf_model_classArrayList, getActivity());
        recyclerView.setAdapter(adapter);



        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (getActivity() != null) {
                    BottomNavigationView bottomNavigationView = getActivity().findViewById(R.id.bottom_navigation);

                    bottomNavigationView.setSelectedItemId(R.id.home);
                }
            }
        });
        swipeRefreshLayout.setColorSchemeColors(Color.parseColor("#D12053"));
        swipeRefreshLayout.setOnRefreshListener(() -> {
            // realistic delay
            Random random = new Random();
            int minTime = 1000;
            int maxTime = 3000;
            int delay = random.nextInt((maxTime - minTime) + 1) + minTime;

            new Handler().postDelayed(() -> swipeRefreshLayout.setRefreshing(false), delay);
        });

        spCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                String category = spCategory.getSelectedItem().toString();
                fetchPDFs(category);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });



        return user_notes_fragment;
    }

    private void fetchPDFs(String category) {
        String url = "https://tayyabaworld.com/maruf/get_pdf.php?category=" + Uri.encode(category);

        RequestQueue queue = Volley.newRequestQueue(getActivity());
        JsonObjectRequest objectRequest = new JsonObjectRequest(Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                pdf_model_classArrayList.clear();

                try {
                    JSONArray jsonArray = jsonObject.getJSONArray("data");
                    for (int x=0;x<jsonArray.length();x++){
                        JSONObject pdf = jsonArray.getJSONObject(x);
                        String title = pdf.getString("title");
                        String filePath = pdf.getString("file_path");
                        pdf_model_classArrayList.add(new Pdf_Model_class(title,filePath));

                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                adapter.notifyDataSetChanged();

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                Toast.makeText(getActivity(), "Error fetching PDFs", Toast.LENGTH_SHORT).show();
                Log.e("PDF_ERROR",volleyError.toString());
                volleyError.printStackTrace();


            }
        });

        queue.add(objectRequest);



    }
}