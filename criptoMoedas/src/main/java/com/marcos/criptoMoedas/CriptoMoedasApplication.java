package com.marcos.criptoMoedas;

import com.marcos.criptoMoedas.Client.ApiCript;
import com.marcos.criptoMoedas.DTO.CritpDto;
import com.marcos.criptoMoedas.Domain.CryptoCurrency;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class CriptoMoedasApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(CriptoMoedasApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        Scanner sc = new Scanner(System.in);
        var dataCript = new ApiCript();

        System.out.print("Digite uma criptoMoeda: ");
        String cript = sc.nextLine();

        var currencyCrypt = new CryptoCurrency(dataCript.searchCript(cript));

        System.out.println(currencyCrypt);

    }
}
