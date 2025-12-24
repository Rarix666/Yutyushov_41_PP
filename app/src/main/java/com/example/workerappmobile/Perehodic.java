package com.example.workerappmobile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class Perehodic extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) { //Переход на главное окно и переход межу окнами задач и чатом
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.main_window);

        TabLayout tabLayout = findViewById(R.id.TabLayout21);
        ViewPager2 pager2 = findViewById(R.id.viewpager21);

        List<Fragment> fragmentList = new ArrayList<>();
        fragmentList.add(new TabLayout_worker());
        fragmentList.add(new TabLayout_chat());

        pager2.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                return fragmentList.get(position);
            }

            @Override
            public int getItemCount() {
                return fragmentList.size();
            }
        });
        new TabLayoutMediator(tabLayout, pager2, ((tab, position) -> {
            if(position == 0){
                tab.setText("Задачи");
            }
            else {
                tab.setText("Чат");
            }
        })).attach();
    }
    public void ProfileClick(View view) { //Переход на форму профиля
        Intent intent = new Intent(this, ProfileActivity.class);
        startActivity(intent);
    }
}
