package christmas.domain.service;

import christmas.domain.model.menu.Menu;
import christmas.domain.model.menu.MenuCategory;
import christmas.domain.repository.MenuRepository;

public class InitialService {

    private final MenuRepository menuRepository;

    public InitialService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public void initialMenus() {
        menuRepository.save(Menu.of(MenuCategory.APPETIZER, "양송이수프", 6_000));
        menuRepository.save(Menu.of(MenuCategory.APPETIZER, "타파스", 5_500));
        menuRepository.save(Menu.of(MenuCategory.APPETIZER, "시저샐러드", 8_000));

        menuRepository.save(Menu.of(MenuCategory.MAIN, "티본스테이크", 55_000));
        menuRepository.save(Menu.of(MenuCategory.MAIN, "바비큐립", 54_000));
        menuRepository.save(Menu.of(MenuCategory.MAIN, "해산물파스타", 35_000));
        menuRepository.save(Menu.of(MenuCategory.MAIN, "크리스마스파스타", 25_000));

        menuRepository.save(Menu.of(MenuCategory.DESERT, "초코케이크", 15_000));
        menuRepository.save(Menu.of(MenuCategory.DESERT, "아이스크림", 5_000));

        menuRepository.save(Menu.of(MenuCategory.DRINK, "제로콜라", 3_000));
        menuRepository.save(Menu.of(MenuCategory.DRINK, "레드와인", 60_000));
        menuRepository.save(Menu.of(MenuCategory.DRINK, "샴페인", 25_000));
    }
}
