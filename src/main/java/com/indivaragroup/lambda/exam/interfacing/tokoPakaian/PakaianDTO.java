package com.indivaragroup.lambda.exam.interfacing.tokoPakaian;

public class PakaianDTO {
    String name;
    String model;
    boolean isLimitedEdition;
    int price;
    String gender;

    public PakaianDTO(String name, String model, boolean isLimitedEdition, int price, String gender) {
        this.name = name;
        this.model = model;
        this.isLimitedEdition = isLimitedEdition;
        this.price = price;
        this.gender = gender;
    }
}
