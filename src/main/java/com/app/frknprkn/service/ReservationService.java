package com.app.frknprkn.service;

import com.app.frknprkn.model.Reservation;
import com.app.frknprkn.repository.ReservationRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @PostConstruct
    public void initData() {
        reservationRepository.save(new Reservation(
                null,
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(1).plusHours(2),
                "CONFIRMED",
                new BigDecimal("150.00")
        ));

        reservationRepository.save(new Reservation(
                null,
                LocalDateTime.now().plusDays(2),
                LocalDateTime.now().plusDays(2).plusHours(3),
                "PENDING",
                new BigDecimal("200.00")
        ));

        reservationRepository.save(new Reservation(
                null,
                LocalDateTime.now().plusDays(3),
                LocalDateTime.now().plusDays(3).plusHours(1),
                "CANCELLED",
                new BigDecimal("75.50")
        ));
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public Reservation getReservationById(Integer id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Reservation with id " + id + " not found"));
    }

    public void insertReservation(Reservation reservation) {
        reservationRepository.save(reservation);
    }

    public void updateReservation(Integer id, Reservation updatedReservation) {
        Reservation existingReservation = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Reservation with id " + id + " not found"));

        existingReservation.setStartDatetime(updatedReservation.getStartDatetime());
        existingReservation.setEndDatetime(updatedReservation.getEndDatetime());
        existingReservation.setStatus(updatedReservation.getStatus());
        existingReservation.setAmount(updatedReservation.getAmount());

        reservationRepository.save(existingReservation);
    }

    public void removeReservation(Integer id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Reservation with id " + id + " not found"));
        reservationRepository.delete(reservation);
    }
}
