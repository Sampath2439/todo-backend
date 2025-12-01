package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.model.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long>{

}
