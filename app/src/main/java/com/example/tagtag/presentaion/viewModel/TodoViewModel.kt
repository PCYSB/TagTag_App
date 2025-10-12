package com.example.tagtag.presentaion.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.tagtag.domain.model.TodoItem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TodoViewModel(private val repository: TodoRepository) : ViewModel() {

    val allTodoItems: StateFlow<List<TodoItem>> = repository.getAllTodoItems()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun insert(text: String) = viewModelScope.launch {
        repository.insert(TodoItem(id = 0, text = text))
    }

    fun toggleComplete(todoItem: TodoItem) = viewModelScope.launch {
        repository.update(todoItem.copy(isCompleted = !todoItem.isCompleted))
    }

    fun delete(todoItem: TodoItem) = viewModelScope.launch {
        repository.delete(todoItem)
    }
}



class TodoViewModelFactory(private val repository: TodoRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TodoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TodoViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}