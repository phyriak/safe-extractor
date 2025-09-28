package com.poc.service;

import com.poc.extractor.Safe;
import com.poc.model.Deal;
import com.poc.model.Instrument;
import com.poc.model.Transaction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
class InstrumentServiceTest {
    private final List<Instrument> instruments = List.of(
            new Instrument("1", null),
            new Instrument("2", new Deal("2", new Transaction("2", "transaction nr 2", 200.0))),
            new Instrument("3", new Deal("3", new Transaction("3", "transaction nr 3", 300.0)))
    );

    private final InstrumentService instrumentService = new InstrumentService(instruments);


    @Test
    void checkExtractorIFisSafeAndNotReturnNullPointerException() {
        //given
        String instrumentId = "1";

        //when
        Optional<Instrument> instrumentDetails = instrumentService.getInstrumentDetails(instrumentId);

        //then
        assertTrue(instrumentDetails.isPresent());
        String safeExtractedWithFallback = Safe.of(instrumentDetails.get())
                .then(Instrument::getDeal)
                .then(Deal::getTransaction)
                .then(Transaction::getDescription)
                .orElse("Empty description");

        assertThat(safeExtractedWithFallback).isEqualTo("Empty description");


        String sut = Safe.get(() -> instrumentDetails.get().getDeal().getTransaction().getDescription()).orElse("Empty description");
        assertThat(sut).isEqualTo("Empty description");
    }
}