package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(
        name = "Accounts",
        description = "Schema to hold Account information of the Eazy Bank account."
)
public class AccountsDto {

    @Schema(
            description = "Account number of the Eazy Bank account",
            example = "1232345345"
    )
    @NotEmpty(message = "AccountNumber can not be empty.")
    @Pattern(regexp = "(^[0-9]{10}$)",message = "AccountNumber must be 10 digits.")
    private Long accountNumber;

    @Schema(
            description = "Account Type of the Eazy Bank account",
            example = "SAVING"
    )
    @NotEmpty(message = "AccountType can not be null or empty.")
    private String accountType;

    @Schema(
            description = "Branch Address of the Eazy Bank account",
            example = "123_chela_bazar."
    )
    @NotEmpty(message = "BranchAddress can not be null or empty.")
    private String branchAddress;
}
