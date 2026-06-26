package com.example.repository;

import com.example.model.Reservation;
import com.example.model.StatutReservation;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository {
    Reservation save(Reservation reservation);
    Optional<Reservation> findById(Long id);
    List<Reservation> findAll();
    void delete(Reservation reservation);
    long count();

    List<Reservation> findByStatut(StatutReservation statut);
    List<Reservation> findByUtilisateurId(Long utilisateurId);
    List<Reservation> findBySalleId(Long salleId);
    List<Reservation> findByPeriode(LocalDateTime debut, LocalDateTime fin);
    Optional<Reservation> findFirstByStatut(StatutReservation statut);
}
