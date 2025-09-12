package com.app.frknprkn.controller;

import com.app.frknprkn.model.Reservation;
import com.app.frknprkn.service.ReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @GetMapping("{id}")
    public Reservation getReservationById(@PathVariable Integer id) {
        return reservationService.getReservationById(id);
    }

    @PostMapping
    public void addNewReservation(@RequestBody Reservation reservation) {
        reservationService.insertReservation(reservation);
    }

    @PutMapping("{id}")
    public void updateReservation(@PathVariable Integer id, @RequestBody Reservation reservation) {
        reservationService.updateReservation(id, reservation);
    }

    @DeleteMapping("{id}")
    public void deleteReservation(@PathVariable Integer id) {
        reservationService.removeReservation(id);
    }
}
