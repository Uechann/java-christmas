package christmas.domain.model.menu;

public class Menu {

    private final MenuCategory menuCategory;
    private final String name;
    private final int price;

    private Menu(MenuCategory menuCategory, String name, int price) {
        this.menuCategory = menuCategory;
        this.name = name;
        this.price = price;
    }

    public static Menu of(MenuCategory menuCategory, String name, int price) {
        return new Menu(menuCategory, name, price);
    }

    public MenuCategory getMenuCategory() {
        return menuCategory;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}
