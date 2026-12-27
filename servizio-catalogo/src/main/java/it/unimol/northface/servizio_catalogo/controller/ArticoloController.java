package it.unimol.northface.servizio_catalogo.controller;

import it.unimol.northface.servizio_catalogo.model.Articolo;
import it.unimol.northface.servizio_catalogo.service.ArticoloService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/prodotti")
public class ArticoloController {
    private final ArticoloService service;

    public ArticoloController(ArticoloService service){
        this.service = service;
}

@GetMapping
public List<Articolo> elenco(){
        return service.elencoArticoli();
    }

    @GetMapping("/{id}")

    public ResponseEntity<Articolo> dettaglio(@PathVariable("id") Long id){
        Articolo articolo = service.trovaId(id);

        if(articolo == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(articolo);
    }
}
