package com.reservacanchas.reservas.entity;

import com.reservacanchas.canchas.entity.Cancha;

import javax.persistence.*;

@Entity
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cancha_id", nullable = false)
    private Cancha cancha; // Relación con la cancha

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private com.reservacanchas.users.entity.User user;

    private java.time.LocalDate fecha;
    private java.time.LocalTime hora;

    public Reserva() {
    }

    public Reserva(Cancha cancha, com.reservacanchas.users.entity.User user, java.time.LocalDate fecha,
            java.time.LocalTime hora) {
        this.cancha = cancha;
        this.user = user;
        this.fecha = fecha;
        this.hora = hora;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cancha getCancha() {
        return cancha;
    }

    public void setCancha(Cancha cancha) {
        this.cancha = cancha;
    }

    public com.reservacanchas.users.entity.User getUser() {
        return user;
    }

    public void setUser(com.reservacanchas.users.entity.User user) {
        this.user = user;
    }

    public java.time.LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(java.time.LocalDate fecha) {
        this.fecha = fecha;
    }

    public java.time.LocalTime getHora() {
        return hora;
    }

    public void setHora(java.time.LocalTime hora) {
        this.hora = hora;
    }
}