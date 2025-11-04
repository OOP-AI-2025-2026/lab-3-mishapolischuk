package org.example.task2;

public class Box {

    private final double length;
    private final double width;
    private final double height;

    public Box(double length, double width, double height) {
        this.length = validateDimension(length, "Довжина");
        this.width = validateDimension(width, "Ширина");
        this.height = validateDimension(height, "Висота");
    }

    private double validateDimension(double dimension, String name) {
        if (dimension <= 0) {
            throw new IllegalArgumentException(name + " повинна бути додатнім числом.");
        }
        return dimension;
    }

    public double getSurfaceArea() {
        return 2 * (length * width + length * height + width * height);
    }

    public double getLateralSurfaceArea() {
        return 2 * height * (length + width);
    }

    public double getVolume() {
        return length * width * height;
    }

    public static void main(String[] args) {
        try {
            // Створюємо об'єкт коробки з коректними параметрами
            Box box = new Box(10.0, 5.0, 8.0);
            System.out.println("Коробку створено успішно.");

            // Виводимо в консоль розраховані значення
            System.out.println("Площа поверхні: " + box.getSurfaceArea());
            System.out.println("Площа бічної поверхні: " + box.getLateralSurfaceArea());
            System.out.println("Об'єм: " + box.getVolume());

            // Спроба створити коробку з некоректним параметром
            System.out.println("\nСпроба створити коробку з нульовою висотою...");
            Box invalidBox = new Box(10.0, 5.0, 0);

        } catch (IllegalArgumentException e) {
            System.err.println("Помилка при створенні коробки: " + e.getMessage());
        }
    }
}