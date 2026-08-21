package util;

import java.time.ZoneId;

public enum FusoHorario {
    SAO_PAULO ("São Paulo", ZoneId.of("America/Sao_Paulo")),
    NOVA_YORK("New York", ZoneId.of("America/New_York")),
    LOS_ANGELES("Los Angeles", ZoneId.of("America/Los_Angeles")),
    TORONTO("Toronto",ZoneId.of("America/Toronto")),
    LONDRES ("Londres", ZoneId.of("Europe/London")),
    LISBOA ("Lisboa", ZoneId.of("Europe/Lisbon")),
    PARIS("Paris", ZoneId.of("Europe/Paris")),
    DUBAI("Dubai", ZoneId.of("Asia/Dubai")),
    TOKYO("Tokyo", ZoneId.of("Asia/Tokyo")),
    SYDNEY("Sydney", ZoneId.of("Australia/Sydney"));

    private final String nome;
    private final ZoneId fusoHorario;

    FusoHorario(String nome, ZoneId fusoHorario) {
        this.nome = nome;
        this.fusoHorario = fusoHorario;
    }

    public String getNome() {
        return nome;
    }

    public ZoneId getFusoHorario() {
        return fusoHorario;
    }
}
