package org.example.it210_hw_day2604.Repository;

import org.example.it210_hw_day2604.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo,Long> {
}
