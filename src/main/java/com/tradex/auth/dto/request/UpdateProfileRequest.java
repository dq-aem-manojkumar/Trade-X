package com.tradex.auth.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateProfileRequest {

    @JsonProperty("first_name")
    @Size(max = 100)
    private String firstName;

    @JsonProperty("last_name")
    @Size(max = 100)
    private String lastName;

    @JsonProperty("phone_number")
    @Size(max = 20)
    private String phone;
}