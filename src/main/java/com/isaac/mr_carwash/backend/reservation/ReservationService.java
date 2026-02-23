package com.isaac.mr_carwash.backend.reservation;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReservationService {
    List<Reservation> findAll();
    Optional<Reservation> findById(UUID id);
    Reservation save(Reservation reservation);
    Optional<Reservation> deleteById(UUID id);
}
