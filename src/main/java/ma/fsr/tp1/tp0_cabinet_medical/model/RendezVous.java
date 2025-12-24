package ma.fsr.tp1.tp0_cabinet_medical.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class RendezVous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime dateRdv;
    private String statut;

    @ManyToOne
    private Patient patient;

    @ManyToOne
    private Medecin medecin;

    // Getters & Setters

    public void setId(Long id) {
        this.id = id;
    }

    public void setDateRdv(LocalDateTime dateRdv) {
    this.dateRdv = dateRdv;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDateRdv() {
    return dateRdv;
    }

    public String getStatut() {
        return statut;
    }

    public Patient getPatient() {
        return patient;
    }

    public Medecin getMedecin() {
        return medecin;
    }
}
