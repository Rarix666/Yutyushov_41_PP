package com.example.workerappmobile;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public class Data implements Parcelable {
    int id;
    String salary;
    String worknum;
    String status;
    public Data(int id, String salary, String worknum, String status){
        this.id = id;
        this.salary = salary;
        this.worknum = worknum;
        this.status = status;
    }
    protected Data(Parcel in){
        id = in.readInt();
        salary = in.readString();
        worknum = in.readString();
        status = in.readString();
    }

    public static final Creator<Data> CREATOR = new Creator<Data>() {
        @Override
        public Data createFromParcel(Parcel in){
            return new Data(in);
        }
        @Override
        public Data[] newArray(int size){
            return new Data[size];
        }
    };
    public void setId(int id){
        this.id = id;
    }
    public int getId(){
        return id;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getSalary() {
        return salary;
    }

    public void setWorknum(String worknum) {
        this.worknum = worknum;
    }

    public String getWorknum() {
        return worknum;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {

    }
}
