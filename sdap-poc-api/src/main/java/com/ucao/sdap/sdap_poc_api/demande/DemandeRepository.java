package com.ucao.sdap.sdap_poc_api.demande;

import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DemandeRepository extends JpaRepository<DemandeAchat, Long> {

    @Query(value = "SELECT nextval('demande_achat_numero_seq')", nativeQuery = true)
    long prochainNumero();

    @EntityGraph(attributePaths = "lignes")
    List<DemandeAchat> findAllByOrderByIdDesc();
}
