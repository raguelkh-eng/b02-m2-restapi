package kh.edu.istad.restapi.dto;

public record UserUpdateRequest (
        String name,
        String username,
        Boolean isActive
){
}
