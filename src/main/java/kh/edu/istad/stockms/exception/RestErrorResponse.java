package kh.edu.istad.restapi.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class RestErrorResponse {
    private String message;
    private Integer status;
    private LocalDateTime timestamp;
    private String details;
}
