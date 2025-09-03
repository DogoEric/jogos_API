package com.example.jogos_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @NotBlank(message = "O gênero é obrigatório")
    private String genero;

    @Min(value = 0, message = "A nota mínima é 0")
    @Max(value = 10, message = "A nota máxima é 10")
    private double nota;

    private String recomendacao; // Ex.: "Bom para jogar com amigos"

    public Jogo() {}

    public Jogo(String nome, String genero, double nota, String recomendacao) {
        this.nome = nome;
        this.genero = genero;
        this.nota = nota;
        this.recomendacao = recomendacao;
    }
    public Long getId() {return id;}

    public void setId(Long id) {this.id = id;}

    public String getNome() {return nome;}

    public void setNome(String nome) {this.nome = nome;}

    public String getGenero() {return genero;}

    public void setGenero(String genero) {this.genero = genero;}

    public double getNota() {return nota;}

    public void setNota(double nota) {this.nota = nota;}

    public String getRecomendacao() {return recomendacao;}

    public void setRecomendacao(String recomendacao) {this.recomendacao = recomendacao;}


}
