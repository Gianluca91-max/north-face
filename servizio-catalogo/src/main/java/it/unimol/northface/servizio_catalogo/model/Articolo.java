package it.unimol.northface.servizio_catalogo.model;

import java.math.BigDecimal;

public record Articolo(Long id, String nome, String categoria,
                       String descrizione, BigDecimal prezzo) {}
