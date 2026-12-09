package ra.demo.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiError <T>{
    private LocalDate timeStamp;
    private String path;
    private T errors;
}
