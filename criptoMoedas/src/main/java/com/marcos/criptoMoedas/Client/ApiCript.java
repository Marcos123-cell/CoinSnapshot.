package com.marcos.criptoMoedas.Client;

import com.marcos.criptoMoedas.DTO.CritpDto;
import com.marcos.criptoMoedas.Domain.CryptoCurrency;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.ObjectMapper;

public class ApiCript {
    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public ApiCript() {
        this.webClient = WebClient
                .builder()
                .baseUrl("https://api.coingecko.com/api/v3")
                .build();

        this.objectMapper = new ObjectMapper();
    }

    public CritpDto searchCript(String c){
        String json = webClient.get()
                .uri("/coins/" + c)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        return objectMapper.readValue(json, CritpDto.class);


    }
}
