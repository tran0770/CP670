package com.example.androidassignments;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButtonToggleGroup;

public class LoginActivity extends AppCompatActivity {

        Button loginButton;
        EditText emailText;
        EditText passwordText;
        SharedPreferences sharedPreferences;
    public final static String EXTRA_MESSAGE =
            "code.android.abdulrahman.com.androidassignments.MESSAGE";
    public String message = "no data from intent";
    private static final String MainTAG = "LoginActivity";
    public static String ListItemsActivity_called= MainTAG;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Connect Java variables to XML views
        emailText = findViewById(R.id.textLogin);
        loginButton = findViewById(R.id.loginButton);
        passwordText = findViewById(R.id.textPassword);

        //create shared preference object
        sharedPreferences = getSharedPreferences("LoginPrefs",MODE_PRIVATE);

        //read saved email
        String emailSaved = sharedPreferences.getString("DefaultEmail","email@domain.com");

        //set email field
        emailText.setText(emailSaved);

        //button interaction
        loginButton.setOnClickListener(view -> {
            //get text for email
            String email = emailText.getText().toString();
            String password = passwordText.getText().toString();

            //empty email check
            if (email.isEmpty()) {
                emailText.setError(getString(R.string.email_empty_error));
                return;
            }

            // email format check
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailText.setError(getString(R.string.email_format_error));
                return;
            }

            // empty password check
            if (password.isEmpty()) {
                passwordText.setError(getString(R.string.password_empty_error));
                return;
            }

            //save to share preference
            SharedPreferences.Editor editor = sharedPreferences.edit();

            //commit change
            editor.putString("DefaultEmail",email);
            editor.commit();

            //Go to MainActivity
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);

            startActivity(intent);
        });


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