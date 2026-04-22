package com.maruf.studentapp;

import static android.app.Activity.RESULT_OK;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.icu.text.CaseMap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.provider.MediaStore;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.card.MaterialCardView;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


public class Admim_Home_Fragment extends Fragment {
    EditText etTitle,etdescription;
    Button btnInset,btn_Alert_All_view;

    MaterialCardView BtnMCQ,Btn_Result,Btn_Contact;

 /// banner image code ///
    private static final int SELECT_IMAGE_CODE = 100;
    ImageView imageView;
    Button btnSelect, btnUpload,image_Banner_All_View;

    Uri imageUri;
    Bitmap bitmap;

    String uploadUrl = "https://tayyabaworld.com/maruf/upload_banner.php";

    /// banner image code ///

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState) {
        View admim_home_fragment = inflater.inflate(R.layout.fragment_admim__home_, container, false);

        etTitle = admim_home_fragment.findViewById(R.id.etTitle);
        etdescription = admim_home_fragment.findViewById(R.id.etdescription);
        btnInset = admim_home_fragment.findViewById(R.id.btnInset);
        btn_Alert_All_view =admim_home_fragment.findViewById(R.id.btn_Alert_All_view);
        BtnMCQ =admim_home_fragment.findViewById(R.id.BtnMCQ);
        Btn_Result =admim_home_fragment.findViewById(R.id.Btn_Result);
        Btn_Contact =admim_home_fragment.findViewById(R.id.Btn_Contact);


        imageView =admim_home_fragment.findViewById(R.id.imageView);
        btnSelect =admim_home_fragment.findViewById(R.id.btnSelect);
        btnUpload =admim_home_fragment.findViewById(R.id.btnUpload);
        image_Banner_All_View =admim_home_fragment.findViewById(R.id.image_Banner_All_View);



        btnInset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Inset_code();
            }
        });

        btn_Alert_All_view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), Alert_All_View_Activity.class));
            }
        });



        /// banner image code ///

        btnSelect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage();
            }
        });

        btnUpload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                uploadImage();
            }
        });

        image_Banner_All_View.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), Banner_all_view_activity.class));
            }
        });
        /// banner image code ///



        Btn_Contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), Admim_contact_activity.class));
            }
        });








        return admim_home_fragment;
    }

    private void Inset_code(){

        String Title = etTitle.getText().toString().trim();
        String description = etdescription.getText().toString().trim();

        if (Title.isEmpty() || description.isEmpty()){
            Toast.makeText(getActivity(),"Please enter Title and Description",Toast.LENGTH_SHORT).show();
            return;
        }
        String url = "https://tayyabaworld.com/maruf/inset_aleat.php?T=" + Title + "&D=" + description;



        RequestQueue queue = Volley.newRequestQueue(getActivity());
        StringRequest request = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String s) {


                Toast.makeText(getActivity(),s,Toast.LENGTH_SHORT).show();

                etTitle.setText("");
                etdescription.setText("");


            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {

            }
        });
        queue.add(request);





    }

    /// banner image code ///
    private void selectImage() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");
        startActivityForResult(intent, SELECT_IMAGE_CODE);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == SELECT_IMAGE_CODE && resultCode == getActivity().RESULT_OK && data != null){
            imageUri = data.getData();
            try {
                if(Build.VERSION.SDK_INT >= 29){
                    bitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(getActivity().getContentResolver(), imageUri));
                } else {
                    bitmap = MediaStore.Images.Media.getBitmap(getActivity().getContentResolver(), imageUri);
                }
                imageView.setImageBitmap(bitmap);
            } catch (IOException e){ e.printStackTrace(); }
        }
    }

    private void uploadImage() {
        if(bitmap == null){
            Toast.makeText(getActivity(), "Select Image First", Toast.LENGTH_SHORT).show();
            return;
        }

        RequestQueue queue = Volley.newRequestQueue(getActivity());
        StringRequest stringRequest = new StringRequest(Request.Method.POST, uploadUrl,
                response -> Toast.makeText(getActivity(), response, Toast.LENGTH_SHORT).show(),
                error -> Toast.makeText(getActivity(), "Upload Failed", Toast.LENGTH_SHORT).show()) {
            @Override
            protected Map<String,String> getParams(){
                Map<String,String> params = new HashMap<>();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG,80,baos);
                String imageData = Base64.encodeToString(baos.toByteArray(), Base64.DEFAULT);
                params.put("image", imageData);
                params.put("name", "banner_"+System.currentTimeMillis()+".jpg");
                return params;
            }
        };
        queue.add(stringRequest);
    }


    /// banner image code ///


}