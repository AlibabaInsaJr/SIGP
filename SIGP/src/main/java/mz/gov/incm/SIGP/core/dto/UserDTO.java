package mz.gov.incm.SIGP.core.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import mz.gov.incm.SIGP.core.enums.Role;

public record UserDTO(

        Long id,

        @NotBlank(message = "User name is required")
        String name,

        @NotBlank(message = "Email is required")
        String email,

        @NotBlank(message = "Password is required")
        String password,

        @NotNull(message = "Role is required")
        Role role,

        @NotNull(message = "Department is required")
        Long departmentId,

        Boolean active
) {}