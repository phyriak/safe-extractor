package com.poc.service;

import com.poc.model.Deal;
import com.poc.model.Instrument;
import com.poc.model.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstrumentService {

    private List<Instrument> instruments = List.of(
            new Instrument("1", new Deal("1", new Transaction("1","transaction nr 1", 100.0))),
            new Instrument("2", new Deal("2", new Transaction("2","transaction nr 2", 200.0))),
            new Instrument("3", new Deal("3", new Transaction("3","transaction nr 3", 300.0)))
    );

    public InstrumentService(List<Instrument> instruments) {
        this.instruments = instruments;
    }


    public Optional<Instrument> getInstrumentDetails(String instrumentId) {
        return instruments.stream()
                .filter(id -> id.getId().equals(instrumentId))
                .findFirst();
    }
}
