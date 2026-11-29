package br.com.baozistore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// A anotação @SpringBootApplication indica que esta é a classe principal da aplicação Spring Boot, habilitando a configuração automática e a varredura de componentes.
@SpringBootApplication
public class BaoziStoreApplication {

    // O método main é o ponto de entrada da aplicação, responsável por iniciar o contexto do Spring Boot.
    public static void main(String[] args) {
        SpringApplication.run(BaoziStoreApplication.class, args);
    }
}
