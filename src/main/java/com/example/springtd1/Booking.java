package com.example.springtd1;

public class Booking {

    private String nomClient;
    private String telephone;
    private String email;
    private int numeroChambre;
    private String descriptionChambre;
    private String dateReservation;

    public Booking() {}

    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getNumeroChambre() { return numeroChambre; }
    public void setNumeroChambre(int numeroChambre) { this.numeroChambre = numeroChambre; }

    public String getDescriptionChambre() { return descriptionChambre; }
    public void setDescriptionChambre(String d) { this.descriptionChambre = d; }

    public String getDateReservation() { return dateReservation; }
    public void setDateReservation(String dateReservation) { this.dateReservation = dateReservation; }
}