package com.ryanmelopd.javafilereader.model;

import lombok.Value;

import java.util.Map;

@Value
public class Registro {
    Map<String, String> campos;
}