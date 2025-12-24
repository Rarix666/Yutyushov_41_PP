package com.example.workerappmobile;

import static com.example.workerappmobile.Supabase.getData;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class TabLayout_worker extends Fragment {

    public static RecyclerView recyclerView;

    @NonNull
    @Override
    public View onCreateView(@NonNull LayoutInflater flater, ViewGroup group, @Nullable Bundle bund){ //Загрузка окна Задач и самих задач
        View view = flater.inflate(R.layout.worker_main, group, false);
        recyclerView = view.findViewById(R.id.Recycle_Task);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        getData(recyclerView);
        return view;
    }
}
