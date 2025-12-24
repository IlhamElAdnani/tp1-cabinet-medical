package ma.fsr.tp1.tp0_cabinet_medical.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime dateConsultation;
    private String rapport;

    @OneToOne
    private RendezVous rendezVous;

    // Getters & Setters

    public Long getId() {
        return id;
    }

    public LocalDateTime getDateConsultation() {
        return dateConsultation;
    }

    public String getRapport() {
        return rapport;
    }

    public RendezVous getRendezVous() {
        return rendezVous;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDateConsultation(LocalDateTime dateConsultation) {
        this.dateConsultation = dateConsultation;
    }

    public void setRapport(String rapport) {
        this.rapport = rapport;
    }

    public void setRendezVous(RendezVous rendezVous) {
        this.rendezVous = rendezVous;
    }
}