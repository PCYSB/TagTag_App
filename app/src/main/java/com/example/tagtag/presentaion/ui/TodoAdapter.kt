package com.example.tagtag.presentaion.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.tagtag.data.db.entity.TodoItem
import com.example.tagtag.databinding.ItemTodoBinding
import com.example.tagtag.presentaion.viewModel.TodoViewModel

class TodoAdapter : ListAdapter<TodoItem, TodoAdapter.TodoViewHolder>(TodoDiffCallback()) {
    var viewModel: TodoViewModel? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val binding = ItemTodoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TodoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val currentItem = getItem(position)
        holder.bind(currentItem, viewModel)
    }

    inner class TodoViewHolder(private val binding: ItemTodoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(todoItem: TodoItem, viewModel: TodoViewModel?) {
            binding.apply {
                todoItemName.text = todoItem.name
                todoItemCheckbox.isChecked = todoItem.isCompleted

                if (todoItem.isCompleted) {
                    todoItemName.paintFlags =
                        todoItemName.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
                } else {
                    todoItemName.paintFlags =
                        todoItemName.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()

                }
                todoItemCheckbox.setOnClickListener {
                    val updatedTodo = todoItem.copy(isCompleted = todoItemCheckbox.isChecked)
                    viewModel?.update(updatedTodo)
                }

                root.setOnClickListener {
                    val updatedTodo = todoItem.copy(isCompleted = !todoItem.isCompleted)
                    viewModel?.update(updatedTodo)
                }
            }
        }
    }
}

class TodoDiffCallback : DiffUtil.ItemCallback<TodoItem>() {
    override fun areItemsTheSame(oldItem: TodoItem, newItem: TodoItem): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: TodoItem, newItem: TodoItem): Boolean {
        return oldItem == newItem
    }
}