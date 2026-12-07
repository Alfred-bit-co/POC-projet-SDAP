package com.ucao.sdap.sdap_poc_api.demande;

import java.time.Year;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DemandeService {

    private final DemandeRepository repository;

    @Transactional
    public DemandeResponse creer(CreerDemandeRequest requete) {
        long sequence = repository.prochainNumero();

        DemandeAchat demande = new DemandeAchat();
        demande.setNumero("DA-%d-%04d".formatted(Year.now().getValue(), sequence));
        demande.setServiceDemandeur(requete.serviceDemandeur());
        demande.setJustification(requete.justification());
        demande.setDateLivraisonSouhaitee(requete.dateLivraisonSouhaitee());

        for (CreerDemandeRequest.LigneRequest l : requete.lignes()) {
            LigneDemande ligne = new LigneDemande();
            ligne.setDesignation(l.designation());
            ligne.setQuantite(l.quantite());
            ligne.setPrixEstime(l.prixEstime());
            demande.ajouterLigne(ligne);
        }

        return DemandeResponse.depuis(repository.save(demande));
    }

    @Transactional(readOnly = true)
    public List<DemandeResponse> lister() {
        return repository.findAllByOrderByIdDesc().stream()
                .map(DemandeResponse::depuis)
                .toList();
    }

    @Transactional(readOnly = true)
    public DemandeResponse trouver(Long id) {
        DemandeAchat demande = repository.findById(id)
                .orElseThrow(() -> new DemandeIntrouvableException(id));
        return DemandeResponse.depuis(demande);
    }
}
