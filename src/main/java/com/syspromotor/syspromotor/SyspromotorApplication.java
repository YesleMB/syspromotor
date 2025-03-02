package com.syspromotor.syspromotor;

import com.syspromotor.syspromotor.domain.entity.Promotor;
import com.syspromotor.syspromotor.repository.PromotorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SyspromotorApplication {

    public static void main(String[] args) {
        SpringApplication.run(SyspromotorApplication.class, args);
    }

 @Bean
CommandLineRunner initDatabase(PromotorRepository repository) {
    return args -> {
      
        System.out.println("Salvando promotor...");
        Promotor p1 = new Promotor();
        p1.setNome("Maria"); 
        p1.setSobrenome("Souza");
        p1.setCep("22222-222");
        p1.setEndereco("Av. Paulista");
        p1.setNumero("2000");
        p1.setBairro("Bela Vista");
        p1.setMunicipio("São Paulo");
        p1.setUf("SP");
        
        repository.save(p1);

        System.out.println("--- 🔍 1. SELECT ALL (findAll) ---");
        repository.findAll().forEach(item -> {
            System.out.println("Encontrado: " + item.getNome() + " | ID: " + item.getId());
        });

        System.out.println("\n--- 🔍 2. SELECT BY ID (findById) ---");
        Promotor pEncontrado = repository.findById(p1.getId()).orElse(null);
        if(pEncontrado != null) {
            System.out.println("Achei pelo ID: " + pEncontrado.getNome());
        }

        System.out.println("\n--- 🔍 3. SELECT POR NOME (Customizado) ---");
    
    };
}
}
