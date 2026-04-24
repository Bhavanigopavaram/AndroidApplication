package com.firstapp.myapplication.network

import com.firstapp.myapplication.model.Todo
import retrofit2.http.GET

interface TodoApi {

    @GET("todos")
    suspend fun getTodos(): List<Todo>
}