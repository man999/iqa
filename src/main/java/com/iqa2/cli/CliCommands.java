package com.iqa2.cli;

public enum CliCommands {
    MENU("menu"),
    LIST("list"),
    ADD("add"),
    EXIT("exit"),
    UNRECOGNIZED("unrecognized");

    private final String lowerCaseName;

    CliCommands(String lowerCaseName) {
        this.lowerCaseName = lowerCaseName;
    }

    public String getLowerCaseName() {
        return lowerCaseName;
    }
}
