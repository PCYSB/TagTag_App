package com.example.tagtag.presentaion.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tagtag.databinding.ActivityMainBinding
import com.example.tagtag.domain.model.TodoItem
import com.example.tagtag.presentaion.viewModel.TodoViewModel
import com.example.tagtag.presentaion.viewModel.TodoViewModelFactory

class MainActivity : AppCompatActivity() {
    private val todoViewModel: TodoViewModel by viewModels {
        (application as TodoApplication).viewModelFactory
    }

    private lateinit var binding: ActivityMainBinding
    private lateinit var todoAdapter: TodoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        todoAdapter = TodoAdapter()
        binding.todoRecyclerView.adapter = todoAdapter
        binding.todoRecyclerView.layoutManager = LinearLayoutManager(this)

/*        todoViewModel.allTodoItems.observe(this) { todoItems ->
            todoAdapter.submitList(todoItems)
        }*/

/*        binding.addButton.setOnClickListener {
            val todoName = binding.todoEditText.text?.toString().orEmpty().trim()
            if (todoName.isNotEmpty()) {
                val newTodo = TodoItem(text = todoName)
                todoViewModel.insert(newTodo)
                binding.todoEditText.text.clear()
            }
        }*/
    }
}