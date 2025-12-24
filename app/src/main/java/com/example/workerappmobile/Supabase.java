package com.example.workerappmobile;

import static android.content.ContentValues.TAG;
import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import java.sql.Time;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Supabase {
    public static void Autorization(Context context, Map<String, Object> arg){ // метод авторизации, предназначенный для обработки получаемых данных
        SupabaseService service = SupabaseClient.getInstance();
        service.autoPost(arg).enqueue(new Callback<List<Map<String, Object>>>() { //Используется для активации SupabaseService, метода autoPost
            @Override
            public void onResponse(Call<List<Map<String, Object>>> call, Response<List<Map<String, Object>>> response) {
                if(response.isSuccessful()){
                    Log.e(TAG, "" + response.body());
                    Log.e(TAG, "" + arg);
                    if(response.body().size() != 0)
                    {
                        Map<String, Object> user = response.body().get(0);

                        SessionVariables.userLogin = (String) arg.getOrDefault("alogin", "");
                        SessionVariables.userId = String.valueOf(user.getOrDefault("id", ""));

                        Double id = (Double) user.get("id"); // Получаем как Double (3.0)
                        SessionVariables.userId = String.valueOf(id.intValue()); // "3"

                        SessionVariables.userName = (String) user.getOrDefault("name", "");
                        SessionVariables.userEmail = (String) user.getOrDefault("mail", "");
                        SessionVariables.userRole = (String) user.getOrDefault("role", "");
                        SessionVariables.userPosts = (String) user.getOrDefault("posts", "");
                        SessionVariables.userBirthday = (String) user.getOrDefault("birthday", "");

                        Log.d("AUTH", "Логин пользователя: " + SessionVariables.userLogin);
                        Log.d("AUTH", "ID пользователя: " + SessionVariables.userId);
                        Log.d("AUTH", "Почта пользователя: " + SessionVariables.userEmail);
                        Log.d("AUTH", "Роль пользователя: " + SessionVariables.userRole);
                        Log.d("AUTH", "ФИО пользователя: " + SessionVariables.userName);
                        Log.d("AUTH", "Должность пользователя: " + SessionVariables.userPosts);
                        Log.d("AUTH", "Дата рождения пользователя: " + SessionVariables.userBirthday);

                        Intent intent = new Intent(context, Perehodic.class);
                        startActivity(context, intent, null);
                    }
                    else
                    {
                        Toast toast = Toast.makeText(context, "Данные введены неверно", Toast.LENGTH_LONG);
                        toast.show();
                    }

                }
                else {
                    Log.e(TAG, "" + response.raw());
                }
            }

            @Override
            public void onFailure(Call<List<Map<String, Object>>> call, Throwable t) {
                t.printStackTrace();
            }
        });
    }
    public static  void getData(RecyclerView recyclerView){ //Метод получения задач сотрудников
        SupabaseService service = SupabaseClient.getInstance();
        List<Data> dataList = new ArrayList<>();
        int userId = Integer.parseInt(SessionVariables.userId);

        Map<String, Object> params = new HashMap<>();
        params.put("p_user_id", userId);
        service.getDataView(params).enqueue(new Callback<List<Map<String, Object>>>() {
            @Override
            public void onResponse(Call<List<Map<String, Object>>> call, Response<List<Map<String, Object>>> response) {
                if(response.isSuccessful()){
                    for(Map<String, Object> item: response.body()){
                        int id = ((Double) item.get("id")).intValue();
                        String salary = (String) item.get("salary");
                        String worknum = (String) item.get("worknum");
                        String status = (String) item.get("status");
                        dataList.add(new Data(id, salary, worknum, status));
                        Log.e(TAG, "" + salary + " " + id + " " + worknum + " " + status);
                    }
                    DataAdapter adapter = new DataAdapter(dataList);
                    recyclerView.setAdapter(adapter);
                }
                else {
                    Log.e(TAG, "" + response.raw());
                }
            }

            @Override
            public void onFailure(Call<List<Map<String, Object>>> call, Throwable t) {
                t.printStackTrace();
            }
        });
    }
    public static  void getDataMessage(RecyclerView recyclerView, int selectedUserId, String selectedUserName){ //Метод получения сообщений
        SupabaseService service = SupabaseClient.getInstance();
        List<DataMessage> dataListMessages = new ArrayList<>();
        int userId = Integer.parseInt(SessionVariables.userId);

        Map<String, Object> params = new HashMap<>();
        params.put("p_user_id", userId); //Отправление в базу данных информации об ID отправителя необходимой для точного вывода сообщений
        params.put("u_user_id", selectedUserId); //Отправление в базу данных информации об ID получателя необходимой для точного вывода сообщений
        service.getDataMessage(params).enqueue(new Callback<List<Map<String, Object>>>() {
            @Override
            public void onResponse(Call<List<Map<String, Object>>> call, Response<List<Map<String, Object>>> response) {
                if(response.isSuccessful()){
                    for(Map<String, Object> item: response.body()){
                        int id = ((Double) item.get("id")).intValue();
                        int sender_id = ((Double) item.get("sender_id")).intValue();;
                        int receiver_id = ((Double) item.get("receiver_id")).intValue();;
                        String text = (String) item.get("text");
                        String time = (String) item.get("time");

                        dataListMessages.add(new DataMessage(id, sender_id, receiver_id, text, time, ""));
                        Log.e(TAG, "" + sender_id + " " + id + " " + receiver_id + " " + text + " " + time);
                    }
                    DataMessagesAdapter adapter = new DataMessagesAdapter(dataListMessages, userId, selectedUserName);
                    recyclerView.setAdapter(adapter);
                }
                else {
                    Log.e(TAG, "" + response.raw());
                }
            }

            @Override
            public void onFailure(Call<List<Map<String, Object>>> call, Throwable t) {
                t.printStackTrace();
            }
        });
    }

    public static void updateTaskStatus(int taskId, String newStatus) { //Метод обновления статуса задач
        SupabaseService service = SupabaseClient.getInstance();

        Map<String, Object> params = new HashMap<>();
        params.put("p_id", taskId);
        params.put("p_status", newStatus);

        service.updateTaskStatus(params).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Log.d("INFO", "Статус обновлен в Supabase");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Log.e("WARN", "Ошибка: " + t.getMessage());
            }
        });
    }
}
