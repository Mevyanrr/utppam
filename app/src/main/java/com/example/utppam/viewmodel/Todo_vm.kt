package com.example.utppam.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.utppam.model.Todo

class TodoViewModel : ViewModel() {
    private val _todoList = mutableStateListOf<Todo>()
    val todoList: List<Todo> = _todoList

    //CREATE
    fun addTodo(title: String) {
        if (title.isBlank()) return
        val newId = (_todoList.maxOfOrNull { it.id } ?: 0) + 1
        _todoList.add(Todo(id = newId, title = title))
    }
    //DEL
    fun deleteTodo(todo: Todo) {
        _todoList.remove(todo)
    }
    //UPDATE
    fun toggleStatus(id: Int) {
        val index = _todoList.indexOfFirst { it.id == id }
        if (index != -1) {
            val todo = _todoList[index]
            _todoList[index] = todo.copy(isCompleted = !todo.isCompleted)
        }
    }

    fun getTodoById(id: Int): Todo? = _todoList.find { it.id == id }
}