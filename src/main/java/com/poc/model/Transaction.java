package com.poc.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class Transaction {
    private final String id;
    private final String description;
    private final double amount;
}
