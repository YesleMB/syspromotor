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

@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor


@Entity

@Table(name = "promo_checklist_itens")
public class Checklist_itens {
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(lombok.AccessLevel.NONE) 
    private Integer id_item;   
    private Integer id_check;
    private Integer pergunta_ordem;
    private String pergunta_texto;
    private String tipo_pergunta;
}
