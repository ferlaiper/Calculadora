package calculadora.dominio;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        EntradaUsuario entrada =  new EntradaUsuario();
        Calculadora calculadora = new Calculadora(menu, entrada);
        calculadora.iniciar();
    }
}
