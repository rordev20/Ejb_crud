/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package academy.learningprogramming.entity;

import jakarta.json.bind.annotation.JsonbDateFormat;
import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 *
 * @author rohit
 */
@Entity
public class Todo {
    
        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private Long id;
        
        @NotEmpty(message = "Task Must be set")
        @Size(min = 10, message = "Task should not be less than 10 characters")
	private String task;
        
        @NotNull(message = "Due date must be set")
        @FutureOrPresent(message = "Due date must be in the present or future")
        @JsonbDateFormat(value = "yyyy-MM-dd")
	private LocalDate dueDate;
        
        private boolean isCompleted;
        private LocalDate dateCompleted;
        private LocalDate dateCreated;
        
        @PrePersist
        private void init() {
            setDateCreated(LocalDate.now());
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        
        public String getTask() {
            return task;
        }

        public void setTask(String task) {
            this.task = task;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public boolean isIsCompleted() {
            return isCompleted;
        }

        public void setIsCompleted(boolean isCompleted) {
            this.isCompleted = isCompleted;
        }

        public LocalDate getDateCompleted() {
            return dateCompleted;
        }

        public void setDateCompleted(LocalDate dateCompleted) {
            this.dateCompleted = dateCompleted;
        }

        public LocalDate getDateCreated() {
            return dateCreated;
        }

        public void setDateCreated(LocalDate dateCreated) {
            this.dateCreated = dateCreated;
        }        
    
}
