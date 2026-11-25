package com.BelleEssence.API_BE.model;

import com.BelleEssence.API_BE.exceptions.NullException;
import com.BelleEssence.API_BE.exceptions.PrecoNullOUNegativoException;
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

    public void setId(Long id) {
        this.id = id;
    }

    public void setServico(String servico) {

        if(servico == null || servico.isBlank()){
            throw new NullException("O serviço não pode ser vazio.");
        }

        this.servico = servico;
    }

    public void setPreco(Double preco) {

        if(preco == null || preco <= 0){
            throw new PrecoNullOUNegativoException("O preço não pode ser nulo ou negativo.");
        }

        this.preco = preco;
    }

    public void setDataAgendamento(LocalDate dataAgendamento) {

        if(dataAgendamento == null){
            throw new NullException("Data de agendamento não pode ser nula.");
        }

        this.dataAgendamento = dataAgendamento;
    }

    public void setHorario(LocalTime horario) {

        if(horario == null){
            throw new NullException("O horário não pode ser nulo.");
        }

        this.turno = horario.isBefore(LocalTime.of(12,0)) ? Turno.MANHA : Turno.TARDE;
        this.horario = horario;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    public void setCliente(Cliente cliente) {

        if(cliente == null){
            throw new NullException("Cliente não pode ser nulo.");
        }

        this.cliente = cliente;
    }

    public void setAdmin(Admin admin) {

        if(admin == null){
            throw new NullException("Admin não pode ser nulo.");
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
