package ru.dvmakashova.ex;

/** Ошибка при работе с базой данных. */
public class DatabaseException extends AppException {

    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }
}
