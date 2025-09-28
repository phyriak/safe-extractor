package com.poc.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class Instrument {
    private final String id;
    private final Deal deal;
}

