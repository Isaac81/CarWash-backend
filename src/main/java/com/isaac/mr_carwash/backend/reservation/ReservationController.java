package com.isaac.mr_carwash.backend.reservation;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/reservation")
public class ReservationController {
    final private ReservationServiceImpl service;

    public ReservationController(ReservationServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Reservation>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> findById(@PathVariable UUID id) {
        Optional<Reservation> reservationOptional = service.findById(id);
        if (reservationOptional.isPresent()) {
            return ResponseEntity.ok(reservationOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<Reservation> create(@RequestBody Reservation reservation) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(reservation));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> update(@PathVariable UUID id, @RequestBody Reservation reservation) {
        Optional<Reservation> reservationOptional = service.findById(id);
        if (reservationOptional.isPresent()) {
            Reservation reservationToUpdate = reservationOptional.orElseThrow();
            reservationToUpdate.setDatetime(reservation.getDatetime());
            reservationToUpdate.setStatus(reservation.getStatus());
            reservationToUpdate.setVehicle(reservation.getVehicle());
            reservationToUpdate.setCustomer(reservation.getCustomer());

            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(reservationToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Reservation> deleteById(@PathVariable UUID id) {
        Optional<Reservation> reservationOptional = service.findById(id);
        if (reservationOptional.isPresent()) {
            Reservation reservationDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.ok(reservationDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
