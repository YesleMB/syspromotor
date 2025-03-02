package com.syspromotor.syspromotor.domain.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.ToString;


@Getter             
@Setter              
@NoArgsConstructor   
@AllArgsConstructor 
@ToString           

@Entity

@Table(name = "promo_funcionarios")

public class Promotor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(lombok.AccessLevel.NONE) 
    private Integer id;

    @Column(nullable = false, length = 150)
    private String nome;
    @Column(nullable = false, length = 150)
    private String sobrenome;
    @Column(nullable = false, length = 9)
    private String cep;
    @Column(nullable = false, length = 250)
    private String endereco;
    @Column(nullable = false, length = 20)
    private String numero;
    @Column(nullable = false, length = 100)
    private String bairro;
    @Column(nullable = false, length = 255)
    private String municipio;
    @Column(nullable = false, length = 2)
    private String uf;
    @Column(length = 2)
    private String tipoFunc;

    
}
