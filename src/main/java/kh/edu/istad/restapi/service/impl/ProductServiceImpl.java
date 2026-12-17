package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.restapi.dto.ProductCreateRequest;
import kh.edu.istad.restapi.dto.ProductResponse;
import kh.edu.istad.restapi.mapper.UseMapper;
import kh.edu.istad.restapi.model.Category;
import kh.edu.istad.restapi.model.Product;
import kh.edu.istad.restapi.repository.CategoryRepository;
import kh.edu.istad.restapi.repository.ProductRepository;
import kh.edu.istad.restapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final UseMapper productMapper;

    @Override
    public ProductResponse create(ProductCreateRequest productCreateRequest) {
        Category category = categoryRepository.findById(productCreateRequest.categoryId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found with id: " + productCreateRequest.categoryId()
                ));

        Product product = productMapper.mapProductCreateRequestToProduct(productCreateRequest);
        product.setCategory(category);

        Product savedProduct = productRepository.save(product);
        return productMapper.productToProductResponse(savedProduct);
    }
}