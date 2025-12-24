package com.example.workerappmobile;

import static com.example.workerappmobile.Supabase.getData;
import static com.example.workerappmobile.Supabase.getDataMessage;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TabLayout_chat extends Fragment {
    public static RecyclerView recyclerView;
    private Spinner spinner;
    private List<Users> userList = new ArrayList<>();
    private String selectedUserName = "Пользователь";

    private EditText editTextMessage;
    private ImageButton buttonSend;

    private Handler handler = new Handler();
    private Runnable refreshRunnable;
    private boolean isRefreshing = false;
    private int selectedUserId = -1;

    @NonNull
    @Override
    public View onCreateView(@NonNull LayoutInflater flater, ViewGroup group, @Nullable Bundle bund){
        View view = flater.inflate(R.layout.chat_form, group, false);

        spinner = view.findViewById(R.id.spinner);

        recyclerView = view.findViewById(R.id.Recycle_Messages);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        editTextMessage = view.findViewById(R.id.editTextMessage);
        buttonSend = view.findViewById(R.id.buttonSend);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Users selectedUser = userList.get(position);
                if (selectedUser.getId() != -1){
                    selectedUserName = selectedUser.getName();
                    loadMessagesForUser(selectedUser.getId(), selectedUserName);
                }
                else {
                    recyclerView.setAdapter(null);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                recyclerView.setAdapter(null); // Очищаем список при отсутствии выбора
            }
        });

        buttonSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendMessage();
            }
        });

        loadUsers();

        refreshRunnable = new Runnable() { // Обновление сообщений в чате каждые 3 секунды
            @Override
            public void run() {
                if (isRefreshing && selectedUserId != -1) {
                    loadMessagesForUser(selectedUserId, selectedUserName);
                    handler.postDelayed(this, 3000);
                }
            }
        };

        return view;
    }

    private void sendMessage() { //Отправление сообщений в чат
        String messageText = editTextMessage.getText().toString().trim();
        if (messageText.isEmpty()) {
            return;
        }

        Users selectedUser = (Users) spinner.getSelectedItem();
        if (selectedUser == null || selectedUser.getId() == -1) {
            Toast.makeText(getContext(), "Выберите пользователя", Toast.LENGTH_SHORT).show();
            return;
        }

        int currentUserId = Integer.parseInt(SessionVariables.userId);
        int receiverId = selectedUser.getId();

        Map<String, Object> params = new HashMap<>();
        params.put("p_sender_id", currentUserId);
        params.put("p_receiver_id", receiverId);
        params.put("p_text", messageText);

        SupabaseService service = SupabaseClient.getInstance(); // Отправка сообщения
        service.sendMessage(params).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    editTextMessage.setText("");

                    loadMessagesForUser(receiverId, selectedUser.getName()); // Обновление списка сообщений
                } else {
                    Log.e("ERROR", "Ошибка отправки: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Log.e("ERROR", "Ошибка сети: ", t);
            }
        });
    }

    private void loadMessagesForUser(int selectedUserId, String selectedUserName) {
        Supabase.getDataMessage(recyclerView, selectedUserId, selectedUserName);

        this.selectedUserId = selectedUserId; // Сохраняем ID выбранного пользователя
        this.selectedUserName = selectedUserName;

        if (selectedUserId != -1) {
            startAutoRefresh();
        }
        else {
            stopAutoRefresh();
        }
    }

    private void loadUsers() {
        SupabaseService service = SupabaseClient.getInstance();

        service.getUsersForChat().enqueue(new Callback<List<Map<String, Object>>>() {
            @Override
            public void onResponse(Call<List<Map<String, Object>>> call,
                                   Response<List<Map<String, Object>>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    userList.clear();

                    userList.add(new Users(-1, "Выберите пользователя"));

                    for (Map<String, Object> item : response.body()) {
                        int id = ((Double) item.get("id")).intValue();
                        String name = (String) item.get("name");
                        userList.add(new Users(id, name));
                    }

                    ArrayAdapter<Users> adapter = new ArrayAdapter<>(
                            getContext(),
                            android.R.layout.simple_spinner_item,
                            userList
                    )
                    {
                        @Override
                        public View getView(int position, View convertView, ViewGroup parent) {
                            View view = super.getView(position, convertView, parent);
                            TextView textView = (TextView) view.findViewById(android.R.id.text1);
                            textView.setTextColor(Color.BLACK);
                            return view;
                        }
                    };


                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinner.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<Map<String, Object>>> call, Throwable t) {
                Log.d("ERROR", "Ошибка загрузки SPINNER в TabLayout_chat");
            }
        });
    }
    private void startAutoRefresh() {
        if (!isRefreshing) {
            isRefreshing = true;
            handler.post(refreshRunnable);
        }
    }

    private void stopAutoRefresh() {
        isRefreshing = false;
        handler.removeCallbacks(refreshRunnable);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        stopAutoRefresh();
    }

    @Override
    public void onPause() {
        super.onPause();
        stopAutoRefresh();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (selectedUserId != -1) {
            startAutoRefresh();
        }
    }
}
