package kh.edu.istad.restapi;

import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.mapper.UseMapper;
import kh.edu.istad.restapi.model.Category;
import kh.edu.istad.restapi.repository.CategoryRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categories")
public class CategoryApiController {

    private final CategoryRepository categoryRepository;
    private final UseMapper useMapper;

    public CategoryApiController(CategoryRepository categoryRepository, UseMapper useMapper) {
        this.categoryRepository = categoryRepository;
        this.useMapper = useMapper;
    }

    @GetMapping
    public List<CategoryResponse> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        return categories.stream()
                .map(useMapper::categoryToCategoryResponse)
                .collect(Collectors.toList());
    }
}
