package com.checkr.interviews;

public class NoSuchEntryException extends Exception {
    public NoSuchEntryException() {
        super("Nenhuma entrada encontrada com os critérios especificados.");
    }
}