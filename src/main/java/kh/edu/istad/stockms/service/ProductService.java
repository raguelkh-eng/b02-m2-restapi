package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.ProductCreateRequest;
import kh.edu.istad.restapi.dto.ProductResponse;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {

    ProductResponse create(ProductCreateRequest productCreateRequest);
}