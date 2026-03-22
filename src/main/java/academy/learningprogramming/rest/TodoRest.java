/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package academy.learningprogramming.rest;

import academy.learningprogramming.entity.Todo;
import academy.learningprogramming.service.TodoService;
import java.util.List;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


/**
 *
 * @author rohit
 */
@Path("todo")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TodoRest {
    
    @Inject
    TodoService todoService;

    //TodoService todoService = new TodoService();
    
    @Path("new")
    @POST
    public Response createTodo(Todo todo) {
        //api/v1/todo/new
        todoService.createTodo(todo);
        return Response.ok(todo).build();  
    }
    
    @Path("update")
    @PUT
    public Response updateTodo(Todo todo) {
        todoService.updateTodo(todo);
        return Response.ok(todo).build(); 
    
    }        
       
    @Path("{id}")
    @GET
    public Todo getTodo(@PathParam("id") Long id) {
        return (Todo) todoService.findTodoById(id);
    
    }

   @Path("list")
   @GET
   public List<Todo> getTodos() {
     return (List<Todo>) todoService.getTodos();
   }
   
   @Path("status")
   @POST
   public Response markAsComplete(@QueryParam("id") Long id) {
       Todo todo = todoService.findTodoById(id);
       todo.setIsCompleted(true);
       todoService.updateTodo(todo);
       return Response.ok(todo).build();
       
   }
   
}
