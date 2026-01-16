package com.marcos.criptoMoedas.Domain;

import com.marcos.criptoMoedas.DTO.CritpDto;
import tools.jackson.databind.exc.InvalidDefinitionException;

import java.time.LocalDate;

public class CryptoCurrency {
    private final String id;
    private final String symbol;
    private final String name;
    private final String genesisDate;

    public CryptoCurrency(CritpDto c) {
        this.id = c.id();
        this.symbol = c.symbol();
        this.name = c.name();
        this.genesisDate = c.genesisDate();

    }

    @Override
    public String toString() {
        return "\n" + id +
                "\n\nNome: " + name +
                "\nSimbolo: " + symbol +
                "\nData de lançamento da moeda: " + genesisDate;
    }
}
