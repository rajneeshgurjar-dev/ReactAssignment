import React from "react";
import TodoItem from "./TodoItem";

function TodoList({ tasks, deleteTask, editTask, toggleComplete }) {
  return (
    <div className="todo-list">
      {tasks.length === 0 ? (
        <p className="no-tasks">No tasks yet! 🎉</p>
      ) : (
        tasks.map((task) => (
          <TodoItem
            key={task.id}
            task={task}
            deleteTask={deleteTask}
            editTask={editTask}
            toggleComplete={toggleComplete}
          />
        ))
      )}
    </div>
  );
}

export default TodoList;
