package org.example.task2;

import java.util.Arrays;

public class Cart {

    private Item[] contents;
    private int index;

    public Cart(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Розмір кошика має бути позитивним");
        }
        this.contents = new Item[capacity];
        this.index = 0;
    }

    public void add(Item item) {
        if (isCartFull() || item == null) {
            return;
        }
        contents[index] = item;
        index++;
    }

    public void removeById(long itemId) {
        int foundItemIndex = findIndexById(itemId);
        if (foundItemIndex != -1) {
            shiftArray(foundItemIndex);
        }
    }

    private void shiftArray(int itemIndex) {
        for (int i = itemIndex; i < index - 1; i++) {
            contents[i] = contents[i + 1];
        }
        contents[index - 1] = null;
        index--;
    }

    private int findIndexById(long itemId) {
        for (int i = 0; i < index; i++) {
            if (contents[i].getId() == itemId) {
                return i;
            }
        }
        return -1; // Елемент не знайдено
    }

    private boolean isCartFull() {
        return index == contents.length;
    }

    public double getTotalPrice() {
        double sum = 0.0;
        for (int i = 0; i < index; i++) {
            sum += contents[i].getPrice();
        }
        return sum;
    }

    public Item[] getItems() {
        return Arrays.copyOf(contents, index);
    }

    @Override
    public String toString() {
        Item[] currentItems = Arrays.copyOf(contents, index);
        return "Cart{" +
                "contents=" + Arrays.toString(currentItems) +
                '}' + "\n";
    }
}