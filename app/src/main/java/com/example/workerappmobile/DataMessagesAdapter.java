package com.example.workerappmobile;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DataMessagesAdapter extends RecyclerView.Adapter<DataMessagesAdapter.DataViewHolder>{
    private List<DataMessage> dataListMessage;
    private int currentUserId;
    private String selectedUserName;
    public DataMessagesAdapter(List<DataMessage> dataListMessage, int currentUserId, String selectedUserName){
        this.dataListMessage = dataListMessage;
        this.currentUserId = currentUserId;
        this.selectedUserName = selectedUserName;
    }
    @NonNull
    @Override
    public DataMessagesAdapter.DataViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_dataview_chat, parent, false);
        return new DataMessagesAdapter.DataViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull DataMessagesAdapter.DataViewHolder holder, int position){
        DataMessage data = dataListMessage.get(position);
        String senderName = data.getSender_id() == currentUserId ? "Я" : selectedUserName;
        holder.textTextView.setText(senderName + ": " + data.getText());

        String timeString = data.getTime();

        if (timeString != null) { //Настройка формата времени доставки сообщения
            String formattedTime = timeString.replaceAll("^\\d{4}-(\\d{2}-\\d{2})[T ](\\d{2}:\\d{2}):\\d{2}.*", "$1 $2");
            if (formattedTime.equals(timeString)) {
                holder.timeTextView.setText(timeString);
            }
            else {
                holder.timeTextView.setText("Дата: " + formattedTime);
            }
        }
        else {
            holder.timeTextView.setText("");
        }

    }
    @Override
    public int getItemCount(){
        return dataListMessage.size();
    }
    static class DataViewHolder extends RecyclerView.ViewHolder{
        TextView textTextView, timeTextView;
        public DataViewHolder(@NonNull View itemView){
            super(itemView);
            textTextView = itemView.findViewById(R.id.Sender);
            timeTextView = itemView.findViewById(R.id.MessageTime);
        }
    }
}
