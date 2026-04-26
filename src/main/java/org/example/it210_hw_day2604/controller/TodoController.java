package org.example.it210_hw_day2604.controller;

import jakarta.validation.Valid;
import org.example.it210_hw_day2604.Repository.TodoRepository;
import org.example.it210_hw_day2604.model.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class TodoController {
    @Autowired
    private TodoRepository todoRepository;
    @GetMapping
    public String listTodo(Model model){
        model.addAttribute("todos", todoRepository.findAll());
        return "todo-list";
    }
    @GetMapping("/add")
    public String addTodo(Model model){
        model.addAttribute("todo",new Todo());
        return "todo-form";
    }
    @PostMapping("/handle-submit")
    public String submitTodo(
            @Valid @ModelAttribute(name = "todo") Todo todo,
            BindingResult result,
            Model model
    ){
        if (result.hasErrors()){
            return "todo-form";
        }
        todoRepository.save(todo);
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String editTodo(
            @PathVariable(name = "id") Long id,
            Model model
    ) {
        Optional<Todo> optional = todoRepository.findById(id);

        if (optional.isEmpty()) {
            return "redirect:/";
        }

        model.addAttribute("todo", optional.get());
        return "todo-form";
    }
    @GetMapping("/delete/{id}")
    public String deleteTodo(
            @PathVariable(name = "id") Long id,
            RedirectAttributes redirectAttributes) {

        if (!todoRepository.existsById(id)) {
            redirectAttributes.addFlashAttribute("message", "Không tìm thấy task!");
            return "redirect:/";
        }

        todoRepository.deleteById(id);

        redirectAttributes.addFlashAttribute("message", "Xóa thành công!");
        return "redirect:/";
    }
}
