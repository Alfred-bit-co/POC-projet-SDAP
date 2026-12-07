package com.ucao.sdap.sdap_poc_api.demande;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public record DemandeResponse(
        Long id,
        String numero,
        String serviceDemandeur,
        String justification,
        LocalDate dateLivraisonSouhaitee,
        StatutDemande statut,
        Instant creeLe,
        BigDecimal montantEstime,
        List<LigneResponse> lignes) {

    public record LigneResponse(String designation, int quantite, BigDecimal prixEstime) {
    }

    static DemandeResponse depuis(DemandeAchat d) {
        List<LigneResponse> lignes = d.getLignes().stream()
                .map(l -> new LigneResponse(l.getDesignation(), l.getQuantite(), l.getPrixEstime()))
                .toList();
        return new DemandeResponse(
                d.getId(), d.getNumero(), d.getServiceDemandeur(), d.getJustification(),
                d.getDateLivraisonSouhaitee(), d.getStatut(), d.getCreeLe(),
                d.montantEstime(), lignes);
    }
}
