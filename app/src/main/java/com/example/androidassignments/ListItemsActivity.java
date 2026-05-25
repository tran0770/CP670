package com.example.androidassignments;

import android.app.Activity;
import android.os.Bundle;

import android.widget.ImageButton;
import android.content.Intent;
import android.provider.MediaStore;
import androidx.annotation.Nullable;
import android.graphics.Bitmap;
import android.widget.Switch;
import android.widget.Toast;
import android.widget.CheckBox;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.util.Log;

public class ListItemsActivity extends AppCompatActivity {

    ImageButton cameraButton;
    Switch currentSwitch;
    CheckBox currentCheckBox;

    private static final int IMAGE_CAPTURE = 1;
    public final static String EXTRA_MESSAGE =
            "code.android.abdulrahman.com.androidassignments.MESSAGE";
    public String message = "no data from intent";
    private static final String MainTAG = "ListItemsActivity";
    public static String ListItemsActivity_called= MainTAG;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_items);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Log.i(MainTAG, "inside onCreate") ;

        cameraButton = findViewById(R.id.imageButton2);

        cameraButton.setOnClickListener(v -> {

            Intent takePictureIntent =
                    new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
                startActivityForResult(
                        takePictureIntent,
                        IMAGE_CAPTURE
                );
            }
        });

        currentSwitch = findViewById(R.id.switch1);

            currentSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {

                CharSequence text;
                int duration;

                if (isChecked) {
                    text = "Switch is On";
                    duration = Toast.LENGTH_SHORT;
                } else {
                    text = "Switch is Off";
                    duration = Toast.LENGTH_LONG;
                }

                Toast toast = Toast.makeText(ListItemsActivity.this, text, duration);
                toast.show();
            });

        currentCheckBox = findViewById(R.id.checkBox2);

        currentCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {

            if (isChecked) {

                AlertDialog.Builder builder =
                        new AlertDialog.Builder(ListItemsActivity.this);

                builder.setTitle(R.string.exit_title)
                        .setMessage(R.string.exit_message)
                        // checked yes
                        .setPositiveButton(R.string.yes, (dialog, id) -> {
                            Intent resultIntent = new Intent();
                            resultIntent.putExtra("Response", "Here is my response");
                            setResult(Activity.RESULT_OK, resultIntent);
                            Log.i("ListItemsActivity", "onFinish");
                            finish();
                        })
                        //check no
                        .setNegativeButton(R.string.no, (dialog, id) -> {
                            currentCheckBox.setChecked(false);
                            dialog.dismiss();
                        })

                        .show();
            }
        });
    }

    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            @Nullable Intent data
    ) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == IMAGE_CAPTURE
                && resultCode == RESULT_OK) {

            Bundle extras = data.getExtras();

            Bitmap imageResult =
                    (Bitmap) extras.get("data");

            cameraButton.setImageBitmap(imageResult);
        }
    }

    private void print(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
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