package com.sep.sep_backend.Profil;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:4200")

public class ProfilController {

    @GetMapping
    public ProfilDto getProfil() {
        // TODO: später echte Daten aus DB / Security
        return new ProfilDto(
                "Ivan Dimi",
                "Aqweivan12313",
                "DE",
                "test Text.",
                5,
                150,
                200
        );
    }
}
