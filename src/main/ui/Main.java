package ui;

/**
 * Launches the PocketCaddy GUI
 */

public class Main {

    public static void main(String[] args) {
        SplashScreen splash = new SplashScreen();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        splash.dispose();
        new PocketCaddyGUI();
    }
}
