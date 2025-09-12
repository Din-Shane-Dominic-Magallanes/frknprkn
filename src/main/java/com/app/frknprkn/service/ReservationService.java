package com.app.frknprkn.service;

import com.app.frknprkn.model.Reservation;
import com.app.frknprkn.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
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
