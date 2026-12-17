package kh.edu.istad.restapi.controller;

import kh.edu.istad.restapi.dto.CategoryCreateRequest;
import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CategoryResponse createCategory(
            @Valid @RequestBody CategoryCreateRequest request) {
        return categoryService.create(request);
    }

    @GetMapping
    public List<CategoryResponse> getAllCategories() {
        return categoryService.getAll();
    }

    @GetMapping("/{id}")
    public CategoryResponse getCategoryById(@PathVariable Integer id) {
        return categoryService.getById(id);
    }

    @GetMapping("/search")
    public List<CategoryResponse> searchCategories(
            @RequestParam String name) {
        return categoryService.searchByName(name);
    }
}