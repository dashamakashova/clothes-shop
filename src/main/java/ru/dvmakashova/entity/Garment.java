package ru.dvmakashova.entity;

/** Изделие собственного производства. */
public class Garment {

    private Long id;
    private final String name;
    private final Category category;
    private final String size;
    private final int price;
    private int quantity;

    /** Для нового изделия: id выдаст база данных при сохранении. */
    public Garment(String name, Category category, String size, int price, int quantity) {
        this(null, name, category, size, price, quantity);
    }

    /** Для изделия, которое уже лежит в базе. */
    public Garment(Long id, String name, Category category, String size, int price, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.size = size;
        this.price = price;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public String getSize() {
        return size;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
