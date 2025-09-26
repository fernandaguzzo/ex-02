package br.com.aweb.manutencao.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "id")
@ToString
public class Manutencao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 3, max = 100)
    @NotBlank
    @Column(length = 100, nullable = false)
    private String title;

    @Size(max = 255)
    @NotBlank
    @Column(length = 255, nullable = false)
    private String descricao;

    @NotBlank
    @Column(length = 100, nullable = false)
    private String responsavel;

    @Column(length = 100)
    private String resolvidoPor;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @NotNull
    @Column(nullable = false)
    @DateTimeFormat(iso = ISO.DATE)
    private LocalDate deadline;

    @Column(nullable = true)
    private LocalDate finishedAt;

    
    @Column(length = 50)
    private String prioridade; 

    @Column(length = 100)
    private String local; 
}