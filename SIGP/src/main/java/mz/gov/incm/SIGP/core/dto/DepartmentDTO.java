package mz.gov.incm.SIGP.core.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DepartmentDTO(
        Long id,

        @NotBlank(message = "Department name is required")
        String name,


        @NotNull(message = "Department code is required")
        @Positive(message = "Department code must be positive")
        Integer code,

        @NotNull(message = "Active status is required")
        Boolean active
) {}