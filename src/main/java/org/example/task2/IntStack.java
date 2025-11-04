package org.example.task2;

import java.util.Arrays;
import java.util.EmptyStackException;

public class IntStack {

    private int[] stackArray;
    private int top;
    private static final int DEFAULT_CAPACITY = 10;

    public IntStack() {
        this.stackArray = new int[DEFAULT_CAPACITY];
        this.top = -1;
    }

    public void push(int value) {
        ensureCapacity();
        this.stackArray[++top] = value;
    }

    public int pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return this.stackArray[top--];
    }

    public int peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return this.stackArray[top];
    }

    public boolean isEmpty() {
        return this.top == -1;
    }

    public int size() {
        return this.top + 1;
    }

    public void clear() {
        this.top = -1;
    }

    private void ensureCapacity() {
        if (size() == this.stackArray.length) {
            int newCapacity = this.stackArray.length * 2;
            this.stackArray = Arrays.copyOf(this.stackArray, newCapacity);
        }
    }

    public static void main(String[] args) {
        IntStack stack = new IntStack();
        System.out.println("Стек порожній? " + stack.isEmpty());

        System.out.println("\nДодаємо елементи: 10, 20, 30");
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Розмір стека: " + stack.size());
        System.out.println("Верхній елемент (peek): " + stack.peek());

        System.out.println("\nВидаляємо елемент (pop): " + stack.pop());
        System.out.println("Новий верхній елемент: " + stack.peek());
        System.out.println("Новий розмір: " + stack.size());

        System.out.println("\nОчищуємо стек...");
        stack.clear();
        System.out.println("Стек порожній? " + stack.isEmpty());

        try {
            System.out.println("\nСпроба взяти елемент з порожнього стека...");
            stack.pop();
        } catch (EmptyStackException e) {
            System.err.println("Помилка: Стек порожній!");
        }
    }
}