package calculadora.dominio;



public class Menu {
    // Classe para exibir as opções e o resultado das opcões.
    Calculos[] operacoes = Calculos.values();

    //opcões
    public void opcoes() {
        System.out.println("----Operações----");
        for (int i = 0; i < operacoes.length; i++) {
            System.out.println((i + 1) + "-"+ operacoes[i].getTipo() + operacoes[i].getSimbolo());
        }
        System.out.println("0 Sair");
    }
 //resultado
    public void exibirResultado(double numero1, double numero2, Calculos operacao, double resultado) {
        System.out.println("Operaçao escolhida: " + operacao.getTipo());
        System.out.printf(">%.2f %c %.2f = %.2f\n", numero1, operacao.getSimbolo(), numero2, resultado);
    }
public void exibirMensagem(String mensagem){
    System.out.println(mensagem);
}
}
