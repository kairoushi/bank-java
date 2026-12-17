package com.bank.study;

public enum DiasSemana {
    SEGUNDA(1),
    TERCA(2),
    QUARTA(3),
    QUINTA(4),
    SEXTA(5),
    SABADO(6),
    DOMINGO(7);

    public int getIdDia() {
        return idDia;
    }

    private final int idDia;

    DiasSemana(int i) {
        this.idDia = i;

    }
}
