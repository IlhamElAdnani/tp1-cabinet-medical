package ma.fsr.tp1.tp0_cabinet_medical.web;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ma.fsr.tp1.tp0_cabinet_medical.model.RendezVous;
import ma.fsr.tp1.tp0_cabinet_medical.service.MedecinService;
import ma.fsr.tp1.tp0_cabinet_medical.service.PatientService;
import ma.fsr.tp1.tp0_cabinet_medical.service.RendezVousService;

@RestController
@RequestMapping("/rendezvous")
public class RendezVousController {

    private final RendezVousService rendezVousService;

    public RendezVousController(RendezVousService rendezVousService,
                                PatientService patientService,
                                MedecinService medecinService) {
        this.rendezVousService = rendezVousService;
    }

    // ➕ Créer un rendez-vous
    @PostMapping
public RendezVous create(@RequestBody RendezVous rdv) {
    return rendezVousService.save(rdv);
}


    @GetMapping
    public List<RendezVous> getAllRendezVous() {
        return rendezVousService.findAll();
    }
}