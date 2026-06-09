package com.its.operazionimenu;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/Operazioni")
public class OperazioniMenuController {


    @GetMapping("/{scelta}")
    public String menu(
            @PathVariable int scelta,
            @RequestParam int n1,
            @RequestParam int n2) {


        switch (scelta) {
            case 1:
                return "Risultato Somma: " + (n1 + n2);
            case 2:
                return "Risultato Sottrazione: " + (n1 - n2);
            case 3:
                return "Risultato Moltiplicazione: " + (n1 * n2);
            case 4:
                if (n2 == 0) {
                    return "Errore: Impossibile dividere per zero!";
                }
                return "Risultato Divisione: " + ((double) n1 / n2);
            default:
                return "Scelta non valida! Usa: 1=Somma, 2=Sottrazione, 3=Moltiplicazione, 4=Divisione";
        }
    }
}




