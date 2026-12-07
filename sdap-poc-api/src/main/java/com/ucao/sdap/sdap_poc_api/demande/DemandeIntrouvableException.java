package com.ucao.sdap.sdap_poc_api.demande;

public class DemandeIntrouvableException extends RuntimeException {
    public DemandeIntrouvableException(Long id) {
        super("Demande introuvable : " + id);
    }
}
