package com.maruf.studentapp;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.HashMap;

public class MCQ_Activity extends AppCompatActivity {

    GridViewbyJuba mainGrid;
    SharedPreferences sharedPreferences;
    TextView tvScore;

    // Back press variables
    private static final int TIME_INTERVAL = 2000;
    private long mBackPressed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mcq);

        // Apply system bar insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mainGrid = findViewById(R.id.mainGrid);
        tvScore = findViewById(R.id.tvScore);
        sharedPreferences = getSharedPreferences(getString(R.string.app_name), MODE_PRIVATE);

        // Tribute dialog
        tributeToAdor();

        // Load question bank
        QuestionCollection.createQuestionBank();

        // Setup grid adapter
        MyAdapter adapter = new MyAdapter();
        mainGrid.setExpanded(true);
        mainGrid.setAdapter(adapter);
        adapter.notifyDataSetChanged();

        // Show last saved score
        String lastScore = sharedPreferences.getString("savedScore", "No Data");
        tvScore.setText(lastScore);

        //================ Back Press Safe Handler ===================
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (mBackPressed + TIME_INTERVAL > System.currentTimeMillis()) {
                    finishAffinity(); // Exit app safely
                } else {
                    Toast.makeText(MCQ_Activity.this, "Press again to exit", Toast.LENGTH_SHORT).show();
                }
                mBackPressed = System.currentTimeMillis();
            }
        });
    }

    //================ Grid Adapter ===================
    private class MyAdapter extends BaseAdapter {

        private LayoutInflater inflater;

        public MyAdapter() {
            this.inflater = (LayoutInflater) MCQ_Activity.this.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        }

        @Override
        public int getCount() {
            return QuestionCollection.questionBank.size();
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }

        @Override
        public View getView(final int position, View convertView, ViewGroup parent) {

            convertView = inflater.inflate(R.layout.grid_item, parent, false);

            ImageView imgIcon = convertView.findViewById(R.id.imgIcon);
            TextView tvTitle = convertView.findViewById(R.id.tvTitle);
            LinearLayout layItem = convertView.findViewById(R.id.layItem);

            HashMap<String, String> mHashMap = QuestionCollection.subjectList.get(position);
            String subjectName = mHashMap.get("subjectName");
            String icon = mHashMap.get("icon");

            if (tvTitle != null) tvTitle.setText(subjectName);

            if (imgIcon != null && icon != null) {
                try {
                    int drawable = Integer.parseInt(icon);
                    imgIcon.setImageResource(drawable);
                } catch (NumberFormatException e) {
                    e.printStackTrace(); // Prevent crash if icon is invalid
                }
            }

            // Grid item animation
            Animation animation = AnimationUtils.loadAnimation(MCQ_Activity.this, R.anim.anim_grid);
            animation.setStartOffset(position * 400);
            convertView.startAnimation(animation);

            layItem.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    QuestionCollection.SUBJECT_NAME = subjectName;
                    QuestionCollection.question_list = QuestionCollection.questionBank.get(position);

                    Intent intent = new Intent(MCQ_Activity.this, QuestionCollection.class);
                    startActivity(intent);
                }
            });

            return convertView;
        }
    }

    //================ Tribute Dialog ===================
    private void tributeToAdor() {
        Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                final Dialog dialog = new Dialog(MCQ_Activity.this);
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                dialog.setCancelable(true);
                dialog.setContentView(R.layout.dialog_tribute);
                dialog.show();

                TextView tvThanks = dialog.findViewById(R.id.tvThanks);
                tvThanks.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
            }
        }, 4000);
    }
}