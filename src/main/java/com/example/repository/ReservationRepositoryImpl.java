package com.example.repository;

import com.example.model.Reservation;
import com.example.model.StatutReservation;
import jakarta.persistence.EntityManager;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class ReservationRepositoryImpl implements ReservationRepository {

    private final EntityManager em;

    public ReservationRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public Reservation save(Reservation reservation) {
        if (reservation.getId() == null) {
            em.persist(reservation);
            return reservation;
        }
        return em.merge(reservation);
    }

    @Override
    public Optional<Reservation> findById(Long id) {
        return Optional.ofNullable(em.find(Reservation.class, id));
    }

    @Override
    public List<Reservation> findAll() {
        return em.createQuery("SELECT r FROM Reservation r ORDER BY r.dateDebut", Reservation.class).getResultList();
    }

    @Override
    public void delete(Reservation reservation) {
        em.remove(em.contains(reservation) ? reservation : em.merge(reservation));
    }

    @Override
    public long count() {
        return em.createQuery("SELECT COUNT(r) FROM Reservation r", Long.class).getSingleResult();
    }

    @Override
    public List<Reservation> findByStatut(StatutReservation statut) {
        return em.createQuery("SELECT r FROM Reservation r WHERE r.statut = :statut ORDER BY r.dateDebut", Reservation.class)
                .setParameter("statut", statut)
                .getResultList();
    }

    @Override
    public List<Reservation> findByUtilisateurId(Long utilisateurId) {
        return em.createQuery("SELECT r FROM Reservation r WHERE r.utilisateur.id = :uid ORDER BY r.dateDebut", Reservation.class)
                .setParameter("uid", utilisateurId)
                .getResultList();
    }

    @Override
    public List<Reservation> findBySalleId(Long salleId) {
        return em.createQuery("SELECT r FROM Reservation r WHERE r.salle.id = :sid ORDER BY r.dateDebut", Reservation.class)
                .setParameter("sid", salleId)
                .getResultList();
    }

    @Override
    public List<Reservation> findByPeriode(LocalDateTime debut, LocalDateTime fin) {
        return em.createQuery(
                "SELECT r FROM Reservation r WHERE r.dateDebut >= :debut AND r.dateFin <= :fin ORDER BY r.dateDebut",
                Reservation.class)
                .setParameter("debut", debut)
                .setParameter("fin", fin)
                .getResultList();
    }

    @Override
    public Optional<Reservation> findFirstByStatut(StatutReservation statut) {
        List<Reservation> results = em.createQuery(
                "SELECT r FROM Reservation r WHERE r.statut = :statut ORDER BY r.id", Reservation.class)
                .setParameter("statut", statut)
                .setMaxResults(1)
                .getResultList();
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }
}
