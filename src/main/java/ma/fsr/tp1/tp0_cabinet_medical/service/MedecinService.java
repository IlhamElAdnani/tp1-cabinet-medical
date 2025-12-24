package ma.fsr.tp1.tp0_cabinet_medical.service;

import java.util.List;

import org.springframework.stereotype.Service;

import ma.fsr.tp1.tp0_cabinet_medical.model.Medecin;
import ma.fsr.tp1.tp0_cabinet_medical.repository.MedecinRepository;

@Service
public class MedecinService {

    private final MedecinRepository medecinRepository;

    public MedecinService(MedecinRepository medecinRepository) {
        this.medecinRepository = medecinRepository;
    }

    public Medecin save(Medecin medecin) {
        return medecinRepository.save(medecin);
    }

    public List<Medecin> findAll() {
        return medecinRepository.findAll();
    }

    public Medecin findById(Long id) {
    return medecinRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Medecin not found"));
}

}

