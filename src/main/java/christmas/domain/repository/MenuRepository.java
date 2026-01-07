package christmas.domain.repository;

import christmas.domain.model.menu.Menu;

import java.util.*;

public class MenuRepository {

    private final Map<String, Menu> menus = new LinkedHashMap<>();

    public void save(Menu menu) {
        menus.put(menu.getName(), menu);
    }

    public Optional<Menu> findByName(String menuName) {
        return Optional.ofNullable(menus.get(menuName));
    }
}
