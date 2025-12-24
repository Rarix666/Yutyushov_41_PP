package com.example.workerappmobile;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DataAdapter extends RecyclerView.Adapter<DataAdapter.DataViewHolder>{
    private List<Data> dataList;
    public DataAdapter(List<Data> dataList){
        this.dataList = dataList;
    }
    @NonNull
    @Override
    public DataViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_dataview_workmain, parent, false);
        return new DataViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull DataViewHolder holder, int position){
        Data data = dataList.get(position);
        holder.salaryTextView.setText("Описание задачи: " + data.getSalary());
        holder.worknumTextView.setText("Дата выполнения: " + data.getWorknum());
        holder.statusTextView.setText("Статус: " + data.getStatus());

        holder.btnInProgress.setOnClickListener(new View.OnClickListener() { //Метод изменения статуса по кнопке
            @Override
            public void onClick(View v) {
                data.setStatus("В процессе");
                holder.statusTextView.setText("Статус: В процессе");
                Supabase.updateTaskStatus(data.getId(), "В процессе");
                Log.d("INFO", "Задача ID: " + data.getId() + " -> В процессе");
            }
        });

        holder.btnCompleted.setOnClickListener(new View.OnClickListener() { //Метод изменения статуса по кнопке
            @Override
            public void onClick(View v) {
                data.setStatus("Выполнено");
                holder.statusTextView.setText("Статус: Выполнено");
                Supabase.updateTaskStatus(data.getId(), "Выполнено");
                Log.d("INFO", "Задача ID: " + data.getId() + " -> Выполнено");
            }
        });
    }
    @Override
    public int getItemCount(){
        return dataList.size();
    }
    static class DataViewHolder extends RecyclerView.ViewHolder{
        TextView salaryTextView, worknumTextView, statusTextView;
        Button btnInProgress, btnCompleted;
        public DataViewHolder(@NonNull View itemView){
            super(itemView);
            salaryTextView = itemView.findViewById(R.id.Salary);
            worknumTextView = itemView.findViewById(R.id.Worknum);
            statusTextView = itemView.findViewById(R.id.Status);

            btnInProgress = itemView.findViewById(R.id.btnInProgressTask);
            btnCompleted = itemView.findViewById(R.id.btnCompletedTask);
        }
    }
}
