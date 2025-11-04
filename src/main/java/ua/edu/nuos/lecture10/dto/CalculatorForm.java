package ua.edu.nuos.lecture10.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CalculatorForm {
    private String operation;

    @Size(max = 20)
    @Pattern(regexp = "^-?\\d*(\\.\\d+)?$", message = "Invalid number")
    private String left;

    @Size(max = 20)
    @Pattern(regexp = "^-?\\d*(\\.\\d+)?$", message = "Invalid number")
    private String right;

    private String result;
}
