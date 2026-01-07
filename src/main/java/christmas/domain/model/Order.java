package christmas.domain.model;

import christmas.domain.model.menu.Menu;

public class Order {

    private Menu menu;
    private int quantity;

    private Order(Menu menu, int quantity) {
        this.menu = menu;
        this.quantity = quantity;
    }

    public static Order of(Menu menu, int quantity) {
        return new Order(menu, quantity);
    }

    public Menu getMenu() {
        return menu;
    }

    public int getQuantity() {
        return quantity;
    }
}
