package com.syspromotor.syspromotor.repository;


import com.syspromotor.syspromotor.domain.entity.Promotor;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromotorRepository extends JpaRepository<Promotor, Integer> {
    List<Promotor> findByNome(String nome);
    List<Promotor> findByUf(String uf);
}