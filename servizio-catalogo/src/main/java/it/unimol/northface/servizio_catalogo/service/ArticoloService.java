package it.unimol.northface.servizio_catalogo.service;

import it.unimol.northface.servizio_catalogo.model.Articolo;
import it.unimol.northface.servizio_catalogo.controller.ArticoloController;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ArticoloService {

    private final List<Articolo> articoli = List.of(
            new Articolo(1L, "Parka in piumino Himalayan", "Da uomo",
                    "Pensata per l'alpinismo e l'avventura ma anche per l'esplorazione " +
                            "urbana e la vita di città", new BigDecimal(400.00)),
            new Articolo(2L, "Giacca Saikuru", "Da donna", "L’imbottitura " +
                    "voluminosa " +
                    "offre un calore elevato quando fa freddo, mentre la silhouette casual " +
                    "rende questa icona The North Face® un modello ideale per " +
                    "la città", new BigDecimal(245.00)));


    public List<Articolo> elencoArticoli() {
        return articoli;
    }
        public Articolo trovaId(Long id){
            return articoli.stream()
                    .filter(p -> p.id().equals(id))
                    .findAny()
                    .orElse(null);
        }
}


