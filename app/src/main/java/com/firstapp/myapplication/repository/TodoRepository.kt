package com.firstapp.myapplication.repository

import com.firstapp.myapplication.model.Todo
import com.firstapp.myapplication.network.TodoApi
import javax.inject.Inject

class TodoRepository
@Inject
constructor(private val api: TodoApi) {
    suspend fun getTodos(): List<Todo> {
        return api.getTodos()
    }
}