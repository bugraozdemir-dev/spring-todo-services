package com.todos.rest.webservices.todorestfulwebservices.todo;

import com.todos.rest.webservices.todorestfulwebservices.exception.TodoNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Service
public class TodoService {
	
	private static List<Todo> todos = new ArrayList<>();
	
	private static int todosCount = 0;
	
	static {
		todos.add(new Todo(++todosCount, "bozdemir","Get AWS Certified",
							LocalDate.now().plusYears(10), false ));
		todos.add(new Todo(++todosCount, "bozdemir","Learn DevOps",
				LocalDate.now().plusYears(11), false ));
		todos.add(new Todo(++todosCount, "bozdemir","Learn Full Stack Development",
				LocalDate.now().plusYears(12), false ));
	}
	
	public List<Todo> findByUsername(String username){
		Predicate<? super Todo> predicate = 
				todo -> todo.getUsername().equalsIgnoreCase(username);
		return todos.stream().filter(predicate).toList();
	}
	
	public Todo addTodo(String username, String description, LocalDate targetDate, boolean done) {
		Todo todo = new Todo(++todosCount,username,description,targetDate,done);
		todos.add(todo);
		return todo;
	}
	
	public void deleteById(int id) {
		Predicate<? super Todo> predicate = todo -> todo.getId() == id;
		todos.removeIf(predicate);
	}

	public Todo findById(int id) {
		Todo todo = todos.stream()
				.filter(t -> t.getId() == id )
				.findFirst()
				.orElseThrow(() -> new TodoNotFoundException("Todo with id " + id + " not found"));;
		return todo;
	}

	public void updateTodoEx(Todo todo) {
		deleteById(todo.getId());
		todos.add(todo);
	}

	public Todo updateTodo(Todo todo) {
		return todos.stream()
				.filter(t -> t.getId() == todo.getId())
				.findFirst()
				.map(existingTodo -> {
					existingTodo.setDescription(todo.getDescription());
					existingTodo.setTargetDate(todo.getTargetDate());
					return existingTodo;
				})
				.orElse(null);
	}
}