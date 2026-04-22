package com.maruf.studentapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Random;

public class Admim_Routine_Fragment extends Fragment {

    EditText etday,etTitle_1,etTitle_2,etTitle_3;

    EditText etClass,etTime;
    Button btn_seve,All_View_Category;
    Button btnInset,btn_All_View_Item;
    MaterialToolbar toolbar;
    private SwipeRefreshLayout swipeRefreshLayout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState) {
        View admim_routine_fragment = inflater.inflate(R.layout.fragment_admim__routine_, container, false);

        etClass = admim_routine_fragment.findViewById(R.id.etClass);
        etTime = admim_routine_fragment.findViewById(R.id.etTime);
        btn_seve = admim_routine_fragment.findViewById(R.id.btn_seve);
        All_View_Category = admim_routine_fragment.findViewById(R.id.All_View_Category);
        swipeRefreshLayout = admim_routine_fragment.findViewById(R.id.swipeRefreshLayout);
        toolbar = admim_routine_fragment.findViewById(R.id.toolbar);




        etday = admim_routine_fragment.findViewById(R.id.etday);
        etTitle_1 = admim_routine_fragment.findViewById(R.id.etTitle_1);
        etTitle_2 = admim_routine_fragment.findViewById(R.id.etTitle_2);
        etTitle_3 = admim_routine_fragment.findViewById(R.id.etTitle_3);
        btnInset = admim_routine_fragment.findViewById(R.id.btnInset);
        btn_All_View_Item = admim_routine_fragment.findViewById(R.id.btn_All_View_Item);


        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (getActivity() != null) {
                    BottomNavigationView bottomNavigationView = getActivity().findViewById(R.id.bottomNavigationView);

                    bottomNavigationView.setSelectedItemId(R.id.home_2);
                }
            }
        });



        /// =================== SwipeRefreshLayout ===================
        swipeRefreshLayout.setColorSchemeColors(Color.parseColor("#D12053"));
        swipeRefreshLayout.setOnRefreshListener(() -> {
            // realistic delay
            Random random = new Random();
            int minTime = 1000;
            int maxTime = 3400;
            int delay = random.nextInt((maxTime - minTime) + 1) + minTime;

            new Handler().postDelayed(() -> swipeRefreshLayout.setRefreshing(false), delay);
        });



        btn_seve.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                seve_Category_lode();
            }
        });

        All_View_Category.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(),Rotin_AllView_Category_Activity.class));
            }
        });











        btnInset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Inset_item_code_lode();
            }
        });


        btn_All_View_Item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(),Routin_item_all_view_activity.class));
            }
        });






        return admim_routine_fragment;
    }




    private void seve_Category_lode(){

        String calss = etClass.getText().toString().trim();
        String time = etTime.getText().toString().trim();


        if (calss.isEmpty() || time.isEmpty()){
            Toast.makeText(getActivity(),"Please enter calss and time ",Toast.LENGTH_SHORT).show();
            return;
        }
        String url = "https://tayyabaworld.com/maruf/routin_category.php?title=" + calss + "&time=" + time   ;



        RequestQueue queue = Volley.newRequestQueue(getActivity());
        StringRequest request = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String s) {


                Toast.makeText(getActivity(),s,Toast.LENGTH_SHORT).show();

                etClass.setText("");
                etTime.setText("");




            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {

            }
        });
        queue.add(request);





    }




    private void Inset_item_code_lode(){
        String day = etday.getText().toString().trim();
        String Title_1 = etTitle_1.getText().toString().trim();
        String Title_2 = etTitle_2.getText().toString().trim();
        String Title_3 = etTitle_3.getText().toString().trim();

        if (day.isEmpty() || Title_1.isEmpty() || Title_2.isEmpty() || Title_3.isEmpty()) {
            Toast.makeText(getActivity(), "Please enter Day and subject", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            // Encode values to handle spaces/special chars
            String url = "https://tayyabaworld.com/maruf/routin_time.php?D="
                    + URLEncoder.encode(day, "UTF-8")
                    + "&title_1=" + URLEncoder.encode(Title_1, "UTF-8")
                    + "&title_2=" + URLEncoder.encode(Title_2, "UTF-8")
                    + "&title_3=" + URLEncoder.encode(Title_3, "UTF-8");

            RequestQueue queue = Volley.newRequestQueue(getActivity());
            StringRequest request = new StringRequest(Request.Method.GET, url,
                    response -> {
                        Toast.makeText(getActivity(), response, Toast.LENGTH_SHORT).show();

                        // Clear EditTexts
                        etday.setText("");
                        etTitle_1.setText("");
                        etTitle_2.setText("");
                        etTitle_3.setText("");
                    },
                    error -> {
                        Toast.makeText(getActivity(), "Network Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
            );

            queue.add(request);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            Toast.makeText(getActivity(), "Encoding Error", Toast.LENGTH_SHORT).show();
        }


    }











}