package com.example.workerappmobile;

import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    public static Map<String,Object> arg = new HashMap<>();

    EditText Login, Password;
    ImageButton btnTogglePassword;
    boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Login = findViewById(R.id.LoginEditText);
        Password = findViewById(R.id.PasswordEditText);

        btnTogglePassword = findViewById(R.id.imageButton);

        btnTogglePassword.setOnClickListener(new View.OnClickListener() { // Обработчик для кнопки отображения пароля
            @Override
            public void onClick(View v) {
                togglePasswordVisibility();
            }
        });
    }

    public void Perehod(View view){ //Обработка полученных данных авторизации
        arg.put("alogin", Login.getText().toString());
        arg.put("apassword", Password.getText().toString());
        Supabase.Autorization( this, arg);
    }

    private void togglePasswordVisibility() { //Отображение пароля и изменение вида кнопки пароля
        if (isPasswordVisible) {
            Password.setInputType(InputType.TYPE_CLASS_TEXT |
                    InputType.TYPE_TEXT_VARIATION_PASSWORD);
            btnTogglePassword.setImageResource(android.R.drawable.ic_menu_view);
        }
        else {
            Password.setInputType(InputType.TYPE_CLASS_TEXT);
            btnTogglePassword.setImageResource(android.R.drawable.ic_menu_close_clear_cancel);
        }

        Password.setSelection(Password.getText().length());
        isPasswordVisible = !isPasswordVisible;
    }
}