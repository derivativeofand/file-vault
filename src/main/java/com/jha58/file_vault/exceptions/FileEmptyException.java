package com.jha58.file_vault.exceptions;

public class FileEmptyException extends RuntimeException{
    public FileEmptyException(String message) {
        super(message);
    }
}
