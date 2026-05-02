package com.library.controller;

import com.library.entity.Author;
import com.library.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @Autowired
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // ---- LIST ALL AUTHORS ----
    @GetMapping
    public String listAuthors(Model model) {
        model.addAttribute("authors", authorService.getAllAuthors());
        model.addAttribute("totalAuthors", authorService.countAuthors());
        return "authors/list";
    }

    // ---- SHOW ADD FORM ----
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("formAction", "Add New Author");
        return "authors/form";
    }

    // ---- HANDLE ADD FORM SUBMISSION ----
    @PostMapping("/add")
    public String addAuthor(@Valid @ModelAttribute("author") Author author,
                            BindingResult result,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("formAction", "Add New Author");
            return "authors/form";
        }
        try {
            authorService.saveAuthor(author);
            redirectAttributes.addFlashAttribute("successMessage", "Author '" + author.getName() + "' added successfully!");
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Data integrity error: " + e.getMessage());
            model.addAttribute("formAction", "Add New Author");
            return "authors/form";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "An error occurred: " + e.getMessage());
            model.addAttribute("formAction", "Add New Author");
            return "authors/form";
        }
        return "redirect:/authors";
    }

    // ---- SHOW EDIT FORM ----
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Author author = authorService.getAuthorByIdOrThrow(id);
            model.addAttribute("author", author);
            model.addAttribute("formAction", "Update Author");
            return "authors/form";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Author not found with id: " + id);
            return "redirect:/authors";
        }
    }

    // ---- HANDLE UPDATE FORM SUBMISSION ----
    @PostMapping("/edit/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @Valid @ModelAttribute("author") Author author,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("formAction", "Update Author");
            return "authors/form";
        }
        try {
            authorService.updateAuthor(id, author);
            redirectAttributes.addFlashAttribute("successMessage", "Author updated successfully!");
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Update failed: " + e.getMessage());
            model.addAttribute("formAction", "Update Author");
            return "authors/form";
        }
        return "redirect:/authors";
    }

    // ---- VIEW SINGLE AUTHOR ----
    @GetMapping("/view/{id}")
    public String viewAuthor(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Author author = authorService.getAuthorByIdOrThrow(id);
            model.addAttribute("author", author);
            return "authors/view";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Author not found.");
            return "redirect:/authors";
        }
    }
}
