package ra.demo.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatusCode;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ApiResponse <T> {
    private boolean success;
    private String message;
    private T data;
    private ApiError<T> error;
    private HttpStatusCode httpStatus;
}
