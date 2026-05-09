package principal;

import vista.LoginView;
import controlador.LoginController;

public class Main {

    public static void main(String[] args) {

        LoginView vista = new LoginView();

        new LoginController(vista);

        vista.setVisible(true);
    }
}