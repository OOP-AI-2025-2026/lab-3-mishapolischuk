package org.example.task2;

public class Order {

    private final long id;
    private final String customer;

    public Order(long id, String customer) {
        this.id = id;
        this.customer = customer;
    }

    public String formOrderBill(Cart cart) {
        StringBuilder builder = new StringBuilder();
        builder.append("Order number ").append(id).append(" for customer ").append(customer);
        builder.append("\n------------------\n");

        Item[] items = cart.getItems();

        for (Item item : items) {
            builder.append("Item id: ").append(item.getId());
            builder.append(" name: ").append(item.getName());
            builder.append(" price: ").append(item.getPrice());
            builder.append("\n");
        }

        builder.append("------------------\n");
        builder.append("Total sum: ").append(cart.getTotalPrice());

        return builder.toString();
    }
}