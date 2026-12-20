package ru.dvmakashova.service;

import ru.dvmakashova.entity.Category;
import ru.dvmakashova.ex.ValidationException;
import ru.dvmakashova.util.StringUtils;

public class GarmentValidator {

    public void validate(String name, Category category, String size, int price, int quantity) {
        if (StringUtils.isNullOrBlank(name)) {
            throw new ValidationException("Название не может быть пустым");
        }
        if (name.trim().length() > 100) {
            throw new ValidationException("Название должно содержать не более 100 символов");
        }
        if (category == null) {
            throw new ValidationException("Категория обязательна");
        }
        if (StringUtils.isNullOrBlank(size)) {
            throw new ValidationException("Размер не может быть пустым");
        }
        if (size.trim().length() > 20) {
            throw new ValidationException("Размер должен содержать не более 20 символов");
        }
        if (price <= 0) {
            throw new ValidationException("Цена должна быть больше нуля");
        }
        if (quantity < 0) {
            throw new ValidationException("Количество не может быть отрицательным");
        }
    }

    public void validateAmount(int amount) {
        if (amount <= 0) {
            throw new ValidationException("Количество должно быть больше нуля");
        }
    }
}
