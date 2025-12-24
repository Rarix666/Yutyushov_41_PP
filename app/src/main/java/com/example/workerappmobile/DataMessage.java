package com.example.workerappmobile;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import java.sql.Time;

public class DataMessage implements Parcelable {
    int id;
    int sender_id;
    int receiver_id;
    String text;
    String time;
    public DataMessage(int id, int sender_id, int receiver_id, String text, String time, String senderName){
        this.id = id;
        this.sender_id = sender_id;
        this.receiver_id = receiver_id;
        this.text = text;
        this.time = time;
    }
    protected DataMessage(Parcel in){
        id = in.readInt();
        sender_id = in.readInt();
        receiver_id = in.readInt();
        text = in.readString();
        time = in.readString();
    }

    public static final Creator<DataMessage> CREATOR = new Creator<DataMessage>() {
        @Override
        public DataMessage createFromParcel(Parcel in){
            return new DataMessage(in);
        }
        @Override
        public DataMessage[] newArray(int size){
            return new DataMessage[size];
        }
    };
    public void setId(int id){
        this.id = id;
    }
    public int getId(){
        return id;
    }

    public void setSender_id(int sender_id) {
        this.sender_id = sender_id;
    }

    public int getSender_id() {
        return sender_id;
    }

    public void setReceiver_id(int receiver_id) {
        this.receiver_id = receiver_id;
    }

    public int getReceiver_id() {
        return receiver_id;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
    public void setTime(String time) {
        this.time = time;
    }

    public String getTime() {
        return time;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {

    }
}
