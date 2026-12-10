
package kh.edu.istad.restapi.mapper;

import kh.edu.istad.restapi.dto.CategoryCreateRequest;
import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.dto.ProductCreateRequest;
import kh.edu.istad.restapi.dto.ProductResponse;
import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.model.Category;
import kh.edu.istad.restapi.model.Product;
import kh.edu.istad.restapi.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UseMapper {

    UserResponse userToUserResponse(User user);

    @Mapping(target = "id", ignore = true)
    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    // Category mappings
    CategoryResponse categoryToCategoryResponse(Category category);

    @Mapping(target = "id", ignore = true)
    Category mapCategoryCreateRequestToCategory(CategoryCreateRequest categoryCreateRequest);

    // Product mappings
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "categoryName", source = "category.name")
    ProductResponse productToProductResponse(Product product);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    Product mapProductCreateRequestToProduct(ProductCreateRequest productCreateRequest);
}
