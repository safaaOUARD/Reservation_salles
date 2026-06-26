package com.example.service;

import com.example.model.Salle;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface SalleService {
    Salle creerSalle(Salle salle);
    Optional<Salle> trouverParId(Long id);
    List<Salle> listerToutes();
    Salle modifier(Salle salle);
    void supprimer(Long id);
    long countRooms();

    List<Salle> findAvailableRooms(LocalDateTime debut, LocalDateTime fin);
    List<Salle> searchRooms(Map<String, Object> criteres);
    List<Salle> getPaginatedRooms(int page, int pageSize);
    int getTotalPages(int pageSize);
}
