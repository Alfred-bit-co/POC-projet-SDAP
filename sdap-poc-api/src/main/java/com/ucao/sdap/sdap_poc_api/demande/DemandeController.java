package com.ucao.sdap.sdap_poc_api.demande;

import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demandes")
@RequiredArgsConstructor
public class DemandeController {

    private final DemandeService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DemandeResponse creer(@Valid @RequestBody CreerDemandeRequest requete) {
        return service.creer(requete);
    }

    @GetMapping
    public List<DemandeResponse> lister() {
        return service.lister();
    }

    @GetMapping("/{id}")
    public DemandeResponse trouver(@PathVariable Long id) {
        return service.trouver(id);
    }
}
