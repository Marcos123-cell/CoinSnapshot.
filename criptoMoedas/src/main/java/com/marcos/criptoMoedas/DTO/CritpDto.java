package com.marcos.criptoMoedas.DTO;

import com.fasterxml.jackson.annotation.JsonAlias;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CritpDto(@JsonAlias("id") String id,
                       @JsonAlias("symbol") String symbol,
                       @JsonAlias("name") String name,
                       @JsonAlias("genesis_date") String genesisDate) {

    @Override
    public String toString() {
        return "\n" + id +
                "\n\nNome: " + name +
                "\nSimbolo: " + symbol +
                "\nData de lançamento da moeda: " + genesisDate;
    }
}
