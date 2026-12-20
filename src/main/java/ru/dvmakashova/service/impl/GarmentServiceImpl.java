package ru.dvmakashova.service.impl;

import ru.dvmakashova.entity.Category;
import ru.dvmakashova.entity.Garment;
import ru.dvmakashova.entity.StockLevel;
import ru.dvmakashova.ex.EntityNotFoundException;
import ru.dvmakashova.ex.NotEnoughStockException;
import ru.dvmakashova.ex.ValidationException;
import ru.dvmakashova.repository.GarmentRepository;
import ru.dvmakashova.service.GarmentService;
import ru.dvmakashova.service.GarmentValidator;

import java.util.List;

public class GarmentServiceImpl implements GarmentService {

    private final GarmentRepository repository;
    private final GarmentValidator validator;

    public GarmentServiceImpl(GarmentRepository repository, GarmentValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Override
    public Garment add(String name, Category category, String size, int price, int quantity) {
        validator.validate(name, category, size, price, quantity);
        return repository.save(new Garment(name.trim(), category, size.trim(), price, quantity));
    }

    @Override
    public Garment getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException(id));
    }

    @Override
    public List<Garment> getAll() {
        return repository.findAll();
    }

    @Override
    public synchronized void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new EntityNotFoundException(id);
        }
    }

    @Override
    public synchronized int sell(Long id, int amount) {
        validator.validateAmount(amount);
        Garment garment = getById(id);
        if (amount > garment.getQuantity()) {
            throw new NotEnoughStockException(amount, garment.getQuantity());
        }
        long total = (long) garment.getPrice() * amount;
        if (total > Integer.MAX_VALUE) {
            throw new ValidationException("Сумма продажи слишком велика");
        }
        garment.setQuantity(garment.getQuantity() - amount);
        repository.save(garment);
        return (int) total;
    }

    @Override
    public synchronized Garment restock(Long id, int amount) {
        validator.validateAmount(amount);
        Garment garment = getById(id);
        long quantity = (long) garment.getQuantity() + amount;
        if (quantity > Integer.MAX_VALUE) {
            throw new ValidationException("Слишком большое количество изделий");
        }
        garment.setQuantity((int) quantity);
        return repository.save(garment);
    }

    @Override
    public List<Garment> findNeedingRestock() {
        return repository.findAll().stream()
                .filter(garment -> StockLevel.of(garment.getQuantity()).needsRestock())
                .toList();
    }
}
