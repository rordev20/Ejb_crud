/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package academy.learningprogramming.service;

import academy.learningprogramming.entity.Todo;
import java.util.List;
import jakarta.transaction.Transactional;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 *
 * @author rohit
 */

@Transactional
@ApplicationScoped
public class TodoService{
    
    @PersistenceContext(unitName = "myPu")
    private EntityManager entityManager;

    public Todo createTodo(Todo todo) {
        entityManager.persist(todo); // Will now be injected properly
        return todo;
    }
    

    
    public Todo updateTodo(Todo todo) {
        entityManager.merge(todo);
        return todo;
    }
    
    public Todo findTodoById(Long id) {
        return entityManager.find(Todo.class, id);
    
    }
    
    public List<Todo> getTodos() {
      return entityManager.createQuery("select t from Todo t", Todo.class).getResultList();
    }

    public Todo findToDoById(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
