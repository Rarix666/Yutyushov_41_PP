package com.example.workerappmobile;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileActivity extends AppCompatActivity {
    private EditText birthdayEditText, emailEditText;
    @Override
    protected void onCreate(Bundle savedInstanceState) { //Отображение данных в профиле
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile_form);

        TextView tvUserInfo = findViewById(R.id.tvUserInfo);
        TextView Name = findViewById(R.id.NameTextView);
        TextView Age = findViewById(R.id.AgeTextView);
        TextView Email = findViewById(R.id.EmailTextView);
        TextView Post = findViewById(R.id.PostTextView);
        TextView Department = findViewById(R.id.DepartmentTextView);

        String info = "Личный кабинет пользователя: " + SessionVariables.userLogin;
        tvUserInfo.setText(info);
        Name.setText("ФИО: " + SessionVariables.userName);
        Age.setText("Дата рождения: " + SessionVariables.userBirthday);
        Email.setText("Почта: " + SessionVariables.userEmail);
        Post.setText("Должность: " + SessionVariables.userRole);
        Department.setText("Отдел: " + SessionVariables.userPosts);

        birthdayEditText = findViewById(R.id.birthdayEditText);
        emailEditText = findViewById(R.id.EmailEditText);

        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            finish();
        });

        Button saveButton = findViewById(R.id.buttonUpdate);
        saveButton.setOnClickListener(v -> {
            Log.d("INFO","Кнопка нажалась");
            updateUserData();
        });
    }

    private void updateUserData() { //Обновление почты и даты рождения в профиле

        TextView Age = findViewById(R.id.AgeTextView);
        TextView Email = findViewById(R.id.EmailTextView);

        if (birthdayEditText == null || emailEditText == null) {
            Log.e("WARN", "EditText поля не инициализированы!");
            Toast.makeText(this, "Ошибка инициализации полей", Toast.LENGTH_SHORT).show();
            return;
        }
        Log.d("INFO", "updateUserData вызван в активности");

        String newEmail = emailEditText.getText().toString().trim();
        String newBirthday = birthdayEditText.getText().toString().trim();

        Log.d("INFO", "Email: " + newEmail);
        Log.d("INFO", "Birthday: " + newBirthday);

        if (newEmail.isEmpty() || newBirthday.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int userId = Integer.parseInt(SessionVariables.userId);
            Log.d("INFO", "User ID: " + userId);

            Map<String, Object> params = new HashMap<>();
            params.put("ids", userId);
            params.put("umail", newEmail);
            params.put("ubirthday", newBirthday);

            Log.d("INFO", "Параметры: " + params.toString());

            SupabaseService service = SupabaseClient.getInstance();
            service.updateUser(params).enqueue(new Callback<Void>() {
                @Override
                public void onResponse(Call<Void> call, Response<Void> response) {
                    Log.d("INFO", "Response code: " + response.code());

                    if (response.isSuccessful()) {
                        Age.setText("Дата рождения: " + newBirthday);
                        Email.setText("Почта: " + newEmail);
                        Toast.makeText(ProfileActivity.this, "Данные обновлены", Toast.LENGTH_SHORT).show();
                        Log.d("INFO", "Данные успешно обновлены");
                    }
                    else {
                        Toast.makeText(ProfileActivity.this, "Ошибка: " + response.code(), Toast.LENGTH_SHORT).show();
                        Log.e("ERROR", "Ошибка ответа: " + response.code());
                    }
                }

                @Override
                public void onFailure(Call<Void> call, Throwable t) {
                    Toast.makeText(ProfileActivity.this, "Ошибка сети: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    Log.e("ERROR", "Ошибка сети: ", t);
                }
            });

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ошибка формата ID пользователя", Toast.LENGTH_SHORT).show();
            Log.e("ERROR", "Ошибка парсинга userId: ", e);
        }
    }
}
