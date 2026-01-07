package christmas;

import christmas.controller.ChristmasController;
import christmas.global.config.DIConfig;

public class Application {
    public static void main(String[] args) {
        DIConfig diConfig = new DIConfig();
        ChristmasController christmasController = diConfig.christmasController();
        christmasController.run();;
    }
}
