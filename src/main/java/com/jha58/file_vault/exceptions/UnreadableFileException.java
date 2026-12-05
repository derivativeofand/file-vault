package com.jha58.file_vault.exceptions;

public class UnreadableFileException extends RuntimeException{
    public UnreadableFileException(String message) {
        super(message);
    }
}
