package com.ucao.sdap.sdap_poc_api.demande;

import jakarta.validation.Valid;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record CreerDemandeRequest(
        @NotBlank @Size(max = 100) String serviceDemandeur,
        @NotBlank @Size(max = 2000) String justification,
        @NotNull @FutureOrPresent LocalDate dateLivraisonSouhaitee,
        @NotEmpty @Valid List<LigneRequest> lignes) {

    public record LigneRequest(
            @NotBlank @Size(max = 200) String designation,
            @Min(1) int quantite,
            @PositiveOrZero BigDecimal prixEstime) {
    }
}
