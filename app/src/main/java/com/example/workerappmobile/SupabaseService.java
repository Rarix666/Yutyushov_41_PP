package com.example.workerappmobile;

import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface SupabaseService {
    String BASE_URL = "https://mxyvgbsuiqovqzmemtfa.supabase.co/rest/v1/";
    String BASE_API = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Im14eXZnYnN1aXFvdnF6bWVtdGZhIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTA4NDc0NjEsImV4cCI6MjA2NjQyMzQ2MX0.CHOjEuYT1V-A-N4QVZ-2FJ_Ev-PhVlphBdL5LpVRZkg";
    @Headers({
            "apikey: " + BASE_API,
            "Authorization: Bearer " + BASE_API,
            "Content-Type: application/json"
    })
    @POST("rpc/Autorization")
    Call<List<Map<String, Object>>> autoPost(@Body Map<String, Object> arg);

    @Headers({
            "apikey: " + BASE_API,
            "Authorization: Bearer " + BASE_API,
            "Content-Type: application/json"
    })
    @POST("rpc/Workerinf_mobile")
    Call<List<Map<String, Object>>> getDataView(@Body Map<String, Object> user_id);

    @Headers({
            "apikey: " + BASE_API,
            "Authorization: Bearer " + BASE_API,
            "Content-Type: application/json"
    })
    @POST("rpc/Message_mobile")
    Call<List<Map<String, Object>>> getDataMessage(@Body Map<String, Object> sender_id);

    @Headers({
            "apikey: " + BASE_API,
            "Authorization: Bearer " + BASE_API,
            "Content-Type: application/json"
    })
    @POST("rpc/update_task_status")
    Call<Void> updateTaskStatus(@Body Map<String, Object> params);

    @Headers({
            "apikey: " + BASE_API,
            "Authorization: Bearer " + BASE_API,
            "Content-Type: application/json"
    })
    @POST("rpc/get_users_for_chat")
    Call<List<Map<String, Object>>> getUsersForChat();

    @Headers({
            "apikey: " + BASE_API,
            "Authorization: Bearer " + BASE_API,
            "Content-Type: application/json"
    })
    @POST("rpc/send_message")
    Call<Void> sendMessage(@Body Map<String, Object> params);

    @Headers({
            "apikey: " + BASE_API,
            "Authorization: Bearer " + BASE_API,
            "Content-Type: application/json"
    })
    @POST("rpc/update_user")
    Call<Void> updateUser(@Body Map<String, Object> params);
}
