package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.CategoryCreateRequest;
import kh.edu.istad.restapi.dto.CategoryResponse;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoryService {

    CategoryResponse create(CategoryCreateRequest categoryCreateRequest);

    List<CategoryResponse> getAll();

    CategoryResponse getById(Integer id);

    List<CategoryResponse> searchByName(String name);
}