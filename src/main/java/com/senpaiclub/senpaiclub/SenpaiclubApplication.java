package com.senpaiclub.senpaiclub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
/*
@SpringBootApplication -> É a anotação da classe main. Ela liga a auto-configuração e manda o Spring escanear as classes
do pacote em busca decomponentes. Pense nela como o interruptor geral do prédio. No SenpaiClub, ela fica em
SenpaiclubApplication, e tudo que você criar dentro desse pacote (ou abaixo) é encontrado sozinho.
*/
public class SenpaiclubApplication {

	public static void main(String[] args) {
		SpringApplication.run(SenpaiclubApplication.class, args);
	}

}
