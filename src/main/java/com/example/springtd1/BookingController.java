package com.example.springtd1;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BookingController {


    private List<Booking> reservations = new ArrayList<>();


    @GetMapping("/booking")
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(reservations);
    }


    @PostMapping("/booking")
    public ResponseEntity<?> createBooking(@RequestBody Booking newBooking) {


        if (newBooking.getNumeroChambre() < 1 || newBooking.getNumeroChambre() > 9) {
            return ResponseEntity
                    .status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .body("Erreur : les numéros de chambres sont compris entre 1 et 9 uniquement.");
        }


        for (Booking b : reservations) {
            if (b.getNumeroChambre() == newBooking.getNumeroChambre()
                    && b.getDateReservation().equals(newBooking.getDateReservation())) {
                return ResponseEntity
                        .status(HttpStatus.CONFLICT)
                        .body("La chambre " + newBooking.getNumeroChambre()
                                + " n'est plus disponible pour le " + newBooking.getDateReservation());
            }
        }


        reservations.add(newBooking);
        return ResponseEntity.ok(reservations);
    }
}