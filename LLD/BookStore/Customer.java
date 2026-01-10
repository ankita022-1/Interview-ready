package LLD.BookStore;

import java.util.List;

public class Customer extends User {
    private Cart cart;
    private List<Order> orderHistory;

    Customer(String id, String name, String email, String password) {
        super(id, name, email, password);
    }


    public Cart getCart() { return cart; }
    public void addToCart(Book book, int qty) { cart.addItem(book, qty); }

    public void placeOrder() {
    }

    public Order[] getOrderHistory() {
        return orderHistory.toArray(new Order[orderHistory.size()]);
    }

    public void writeReview(Book book1, int i, String s) {
    }
}
