package com.ucao.sdap.sdap_poc_api.demande;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "demande_achat")
@Getter
@Setter
@NoArgsConstructor
public class DemandeAchat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String numero;

    @Column(name = "service_demandeur", nullable = false, length = 100)
    private String serviceDemandeur;

    @Column(nullable = false, length = 2000)
    private String justification;

    @Column(name = "date_livraison_souhaitee", nullable = false)
    private LocalDate dateLivraisonSouhaitee;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatutDemande statut = StatutDemande.SOUMISE;

    @Column(name = "cree_le", nullable = false, updatable = false)
    private Instant creeLe;

    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneDemande> lignes = new ArrayList<>();

    @PrePersist
    void avantInsertion() {
        this.creeLe = Instant.now();
    }

    public void ajouterLigne(LigneDemande ligne) {
        lignes.add(ligne);
        ligne.setDemande(this);
    }

    public BigDecimal montantEstime() {
        return lignes.stream()
                .map(l -> l.getPrixEstime() == null
                        ? BigDecimal.ZERO
                        : l.getPrixEstime().multiply(BigDecimal.valueOf(l.getQuantite())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
