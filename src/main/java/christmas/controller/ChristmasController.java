package christmas.controller;

import christmas.domain.service.InitialService;

public class ChristmasController {

    private final InitialService initialService;

    public ChristmasController(InitialService initialService) {
        this.initialService = initialService;
    }

    public void run() {
        initialService.initialMenus();


    }
}
