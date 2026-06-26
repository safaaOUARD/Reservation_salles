package com.example.service;

import com.example.model.Reservation;
import com.example.model.StatutReservation;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ReservationService {
    Reservation creerReservation(Reservation reservation);
    Optional<Reservation> trouverParId(Long id);
    List<Reservation> listerToutes();
    Reservation modifier(Reservation reservation);
    void annuler(Long id);

    List<Reservation> findByStatut(StatutReservation statut);
    List<Reservation> findByUtilisateur(Long utilisateurId);
    List<Reservation> findBySalle(Long salleId);
    List<Reservation> findByPeriode(LocalDateTime debut, LocalDateTime fin);
}
