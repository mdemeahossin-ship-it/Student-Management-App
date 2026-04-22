package com.maruf.studentapp;


import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.textfield.TextInputEditText;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Random;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class Admim_Notes_Fragment extends Fragment {

    EditText etTitle;
    Spinner spCategory;
    Button btnChoose, btnUpload,btn_PDF_All_View;
    Uri pdfUri;

    MaterialToolbar toolbar;
    private SwipeRefreshLayout swipeRefreshLayout;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState) {
        View admim_notes_fragment = inflater.inflate(R.layout.fragment_admim__notes_, container, false);


        etTitle = admim_notes_fragment.findViewById(R.id.etTitle);
        spCategory =admim_notes_fragment.findViewById(R.id.spCategory);
        btnChoose =admim_notes_fragment.findViewById(R.id.btnChoose);
        btnUpload = admim_notes_fragment.findViewById(R.id.btnUpload);
        btn_PDF_All_View = admim_notes_fragment.findViewById(R.id.btn_PDF_All_View);
        swipeRefreshLayout = admim_notes_fragment.findViewById(R.id.swipeRefreshLayout);
        toolbar = admim_notes_fragment.findViewById(R.id.toolbar);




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


        // Select PDF from phone
        btnChoose.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.setType("application/pdf");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            startActivityForResult(Intent.createChooser(intent, "Select PDF"), 101);
        });

        // Upload PDF to server

        btnUpload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(pdfUri == null){
                    Toast.makeText(getContext(), "Select PDF File", Toast.LENGTH_SHORT).show();
                    return;
                }
                uploadPDF();
            }
        });


        btn_PDF_All_View.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), Pdf_all_view_activity.class));

            }
        });


        return admim_notes_fragment;
    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 101 && resultCode == getActivity().RESULT_OK && data != null){
            pdfUri = data.getData();
            Toast.makeText(getContext(), "PDF Loaded Successfully", Toast.LENGTH_SHORT).show();
        }
    }

    private void uploadPDF()

    {try {
        InputStream inputStream = getContext().getContentResolver().openInputStream(pdfUri);
        if (inputStream == null) return;

        ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int len;
        while ((len = inputStream.read(buffer)) != -1) {
            byteBuffer.write(buffer, 0, len);
        }
        byte[] pdfData = byteBuffer.toByteArray();
        inputStream.close();

        RequestBody requestBody = new MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart("title", etTitle.getText().toString())
                .addFormDataPart("category", spCategory.getSelectedItem().toString())
                .addFormDataPart("pdf", "file.pdf",
                        RequestBody.create(pdfData, MediaType.parse("application/pdf")))
                .build();

        // ৩. Request সরাসরি এখানে তৈরি করুন (আগের স্কোপ এরর আর হবে না)
        Request request = new Request.Builder()
                .url("https://tayyabaworld.com/maruf/upload.php")
                .post(requestBody)
                .build();

        OkHttpClient client = new OkHttpClient();
        client.newCall(request).enqueue(new okhttp3.Callback() {
            @Override
            public void onFailure(okhttp3.Call call, java.io.IOException e) {
                getActivity().runOnUiThread(() ->
                        Toast.makeText(getContext(), "Upload Failed: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }

            @Override
            public void onResponse(okhttp3.Call call, okhttp3.Response response) throws java.io.IOException {
                String resp = response.body().string();
                getActivity().runOnUiThread(() ->
                        Toast.makeText(getContext(), "Server Response: " + resp, Toast.LENGTH_LONG).show());
            }
        });

    } catch (Exception e) {
        e.printStackTrace();
        Toast.makeText(getContext(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
    }
    } 


}