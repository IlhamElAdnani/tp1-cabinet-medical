package ma.fsr.tp1.tp0_cabinet_medical.web;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ma.fsr.tp1.tp0_cabinet_medical.model.Medecin;
import ma.fsr.tp1.tp0_cabinet_medical.service.MedecinService;

@RestController
@RequestMapping("/medecins")
public class MedecinController {

    private final MedecinService medecinService;

    public MedecinController(MedecinService medecinService) {
        this.medecinService = medecinService;
    }

    @PostMapping
    public Medecin createMedecin(@RequestBody Medecin medecin) {
        return medecinService.save(medecin);
    }


    @GetMapping
    public List<Medecin> getAllMedecins() {
        return medecinService.findAll();
    }
}