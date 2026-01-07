package christmas.domain.model;

import christmas.domain.model.menu.Menu;
import christmas.domain.model.menu.MenuCategory;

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

    public int getOrderPrice() {
        return menu.getPrice() * quantity;
    }

    public boolean isDesertMenu() {
        return menu.getMenuCategory().equals(MenuCategory.DESERT);
    }

    public boolean isMainMenu() {
        return menu.getMenuCategory().equals(MenuCategory.MAIN);
    }
}
