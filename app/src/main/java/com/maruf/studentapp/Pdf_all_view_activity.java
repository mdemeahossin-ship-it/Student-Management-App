package com.maruf.studentapp;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.AdapterView;
import android.widget.Spinner;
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

public class Pdf_all_view_activity extends AppCompatActivity {

    Spinner spCategory;
    RecyclerView recyclerView;
    Pdf_all_View_Adaptar adaptar;
    List<Pdf_all_view_model>list;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pdf_all_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        list = new ArrayList<>();

        spCategory =findViewById(R.id.spCategory);
        recyclerView =findViewById(R.id.recyclerView);


        recyclerView.setLayoutManager(new LinearLayoutManager(Pdf_all_view_activity.this));
        adaptar = new Pdf_all_View_Adaptar(list, Pdf_all_view_activity.this);
        recyclerView.setAdapter(adaptar);


        spCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                String category = spCategory.getSelectedItem().toString();
                fetchPDFs(category);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });



    }

    private void fetchPDFs(String category) {
        String url = "https://tayyabaworld.com/maruf/get_pdf.php?category=" + Uri.encode(category);

        RequestQueue queue = Volley.newRequestQueue(Pdf_all_view_activity.this);
        JsonObjectRequest objectRequest = new JsonObjectRequest(Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                list.clear();

                try {
                    JSONArray jsonArray = jsonObject.getJSONArray("data");
                    for (int x=0;x<jsonArray.length();x++){
                        JSONObject pdf = jsonArray.getJSONObject(x);
                        String id = pdf.getString("id");
                        String title = pdf.getString("title");
                        String filePath = pdf.getString("file_path");
                        list.add(new Pdf_all_view_model(id,title,filePath));

                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                adaptar.notifyDataSetChanged();

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                Toast.makeText(Pdf_all_view_activity.this, "Error fetching PDFs", Toast.LENGTH_SHORT).show();
                Log.e("PDF_ERROR",volleyError.toString());
                volleyError.printStackTrace();


            }
        });

        queue.add(objectRequest);



    }


}