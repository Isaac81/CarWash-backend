package com.isaac.mr_carwash.backend.reservation;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ReservationServiceImpl implements ReservationService {
    final private ReservationRepository repository;

    public ReservationServiceImpl(ReservationRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Reservation> findAll() {
        return (List<Reservation>) repository.findAll();
    }

    @Override
    public Optional<Reservation> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public Reservation save(Reservation reservation) {
        return repository.save(reservation);
    }

    @Override
    public Optional<Reservation> deleteById(UUID id) {
        Optional<Reservation> reservationDeleted = repository.findById(id);
        repository.deleteById(id);
        return reservationDeleted;
    }
}
