package christmas.global.config;

import christmas.controller.ChristmasController;
import christmas.domain.repository.MenuRepository;
import christmas.domain.service.InitialService;
import christmas.view.InputView;
import christmas.view.OutputView;

public final class DIConfig {

    private final MenuRepository menuRepository = new MenuRepository();

    public ChristmasController christmasController() {
        return new ChristmasController(
                initialService(),
                inputView(),
                outputView()
        );
    }

    public InitialService initialService() {
        return new InitialService(
                menuRepository()
        );
    }

    public InputView inputView() {
        return new InputView();
    }

    public OutputView outputView() {
        return new OutputView();
    }

    public MenuRepository menuRepository() {
        return menuRepository;
    }
}