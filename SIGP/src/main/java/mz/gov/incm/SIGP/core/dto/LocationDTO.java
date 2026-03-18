package mz.gov.incm.SIGP.core.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LocationDTO(

        Long id,

        @NotBlank(message = "Location name is required")
        String name,

        @NotNull(message = "Location code is required")
        @Positive(message = "Location code must be positive")
        Integer code,

        @NotNull(message = "Active status is required")
        Boolean active,

        @NotNull(message = "Department id is required")
        Long departmentId
) {}