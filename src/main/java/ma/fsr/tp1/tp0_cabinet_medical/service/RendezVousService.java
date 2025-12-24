package ma.fsr.tp1.tp0_cabinet_medical.service;

import java.util.List;

import org.springframework.stereotype.Service;

import ma.fsr.tp1.tp0_cabinet_medical.model.RendezVous;
import ma.fsr.tp1.tp0_cabinet_medical.repository.RendezVousRepository;

@Service
public class RendezVousService {

    private final RendezVousRepository  rendezvousRepository;

    public  RendezVousService( RendezVousRepository rendezvousRepository) {
        this.rendezvousRepository = rendezvousRepository;
    }

    public  RendezVous save(RendezVous rendezvous) {
        return rendezvousRepository.save(rendezvous);
    }

    public List<RendezVous> findAll() {
        return rendezvousRepository.findAll();
    }

    public RendezVous findById(Long id) {
    return rendezvousRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("RendezVous not found"));
}

}
