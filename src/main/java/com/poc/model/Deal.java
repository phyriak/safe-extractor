package com.poc.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class Deal {
    private final String id;
    private final Transaction transaction;
}
