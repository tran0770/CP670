package com.example.androidassignments;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.content.Intent;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button mainButton;
    public final static String EXTRA_MESSAGE =
            "code.android.abdulrahman.com.androidassignments.MESSAGE";
    public String message = "no data from intent";
    private static final String MainTAG = "MainActivity";
    public static String ListItemsActivity_called= MainTAG;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mainButton = findViewById(R.id.button);

        mainButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, ListItemsActivity.class);
            startActivityForResult(intent, 10);
        });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 10) {
            if (resultCode == MainActivity.RESULT_OK) {
                String messageResult = data.getStringExtra("Response");
                Toast.makeText(
                        this,
                        "ListItemsActivity passed: " + messageResult,
                        Toast.LENGTH_SHORT
                ).show();

                Log.i(MainTAG, "Returned to MainActivity.onActivityResult");
            }
        }
    }


    @Override
    protected void onResume() {
        super.onResume();

        ListItemsActivity_called = ListItemsActivity_called + "\n from "
                +MainTAG+  "  onResume method invoked  "  ;
        Log.i(MainTAG, "inside onResume") ;
    }

    @Override
    protected void onStart() {
        super.onStart();

        ListItemsActivity_called = ListItemsActivity_called + "\n from "
                +MainTAG +  " onStart method invoked  " ;
        Log.i(MainTAG, "inside onStart") ;
    }

    @Override
    protected void onPause() {
        super.onPause();

        ListItemsActivity_called = ListItemsActivity_called + "\n from "
                +MainTAG+  "  onPause method invoked  " ;
        Log.i(MainTAG, "inside onPause") ;

    }

    @Override
    protected void onStop() {
        super.onStop();


        ListItemsActivity_called = ListItemsActivity_called + "\n from "
                +MainTAG+  " onStop method invoked " ;
        Log.i(MainTAG, "inside onStop") ;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        ListItemsActivity_called = ListItemsActivity_called + "\n from "
                +MainTAG+  "  onDestroy  method invoked  "  ;
        Log.i(MainTAG, "inside onDestroy") ;
    }
}