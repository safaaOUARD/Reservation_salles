package com.example.repository;

import com.example.model.Salle;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface SalleRepository {
    Salle save(Salle salle);
    Optional<Salle> findById(Long id);
    List<Salle> findAll();
    void delete(Salle salle);
    long count();

    List<Salle> findAvailableRooms(LocalDateTime debut, LocalDateTime fin);
    List<Salle> searchRooms(Map<String, Object> criteres);
    List<Salle> findPaginated(int page, int pageSize);
}
