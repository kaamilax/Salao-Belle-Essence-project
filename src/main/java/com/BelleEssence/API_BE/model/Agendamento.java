package com.BelleEssence.API_BE.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "agendamentos")
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String servico;

    @Column(nullable = false)
    private Double preco;

    @Column(nullable = false)
    private LocalDate dataAgendamento;

    @Column(nullable = false)
    private LocalTime horario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Turno turno;

    @Column(nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "admin_id", nullable = false)
    private Admin admin;

    @PrePersist
    public void onCreate(){
        this.criadoEm = LocalDateTime.now();
    }

    public Agendamento(){

    }

    public Agendamento(Cliente cliente, Admin admin, String servico, Double preco, LocalTime horario, LocalDate dataAgendamento){
        setCliente(cliente);
        setAdmin(admin);
        setServico(servico);
        setPreco(preco);
        setHorario(horario);
        setDataAgendamento(dataAgendamento);

    }

    public void setServico(String servico) {

        if(servico == null || servico.isBlank()){
            throw new IllegalArgumentException("The service cannot be null.");
        }

        this.servico = servico;
    }

    public void setPreco(Double preco) {

        if(preco == null || preco <= 0){
            throw new IllegalArgumentException("The price cannot be null or have a negative value.");
        }

        this.preco = preco;
    }

    public void setDataAgendamento(LocalDate dataAgendamento) {

        if(dataAgendamento == null){
            throw new IllegalArgumentException("The scheduling date cannot be null.");
        }

        this.dataAgendamento = dataAgendamento;
    }

    public void setHorario(LocalTime horario) {

        if(horario == null){
            throw new IllegalArgumentException("The time cannot be null");
        }

        this.turno = horario.isBefore(LocalTime.of(12,0)) ? Turno.MANHA : Turno.TARDE;
        this.horario = horario;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    public void setCliente(Cliente cliente) {

        if(cliente == null){
            throw new IllegalArgumentException("The client cannot be null.");
        }

        this.cliente = cliente;
    }

    public void setAdmin(Admin admin) {

        if(admin == null){
            throw new IllegalArgumentException("The specialist/admin cannot be null.");
        }

        this.admin = admin;
    }

    public Long getId() {
        return id;
    }

    public String getServico() {
        return servico;
    }

    public Double getPreco() {
        return preco;
    }

    public LocalDate getDataAgendamento() {
        return dataAgendamento;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public Turno getTurno() {
        return turno;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Admin getAdmin() {
        return admin;
    }
}
