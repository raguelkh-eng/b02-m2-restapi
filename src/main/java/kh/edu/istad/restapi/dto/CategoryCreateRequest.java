package kh.edu.istad.restapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryCreateRequest(
        @NotBlank(message = "Category name is required")
        @Size(max = 30, message = "Category name must not exceed 30 characters")
        String name,

        @NotBlank(message = "Category icon is required")
        String icon
) {
}