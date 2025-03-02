package com.syspromotor.syspromotor.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter             
@Setter              
@NoArgsConstructor   
@AllArgsConstructor 
@ToString   

@Entity

@Table(name = "promo_clientes")
public class Cliente {
         @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(lombok.AccessLevel.NONE) 
    private Integer codcli;

        @Column(nullable = false,length = 1)
        private String tipoPessoa;
        @Column(nullable = false,length = 14)
        private String cgc;
        @Column(nullable = false,length = 255)
        private String cliente;
        @Column(nullable = false,length = 255)
        private String fantasia;
        

    
}
