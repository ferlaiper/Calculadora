package calculadora.dominio;

public class Calculadora {
    private final Menu menu;
    private final EntradaUsuario entrada;
    private int operacoesRealizadas;

    public Calculadora(Menu menu, EntradaUsuario entrada ) {

        this.menu = menu;
        this.entrada = entrada;
    }

    public void iniciar() {
        boolean continuar = true;

        while (continuar) {

            executarOpcoes();
            continuar = entrada.desejaContinuar();

        }

        finalizar();

    }

    private void executarOpcoes() {

        menu.opcoes();

        int opcao = entrada.lerOpcao();

        if (opcao == 0) {
            menu.exibirMensagem("Operação cancelada pelo usuario.");
            return;

        }


        double num1 = entrada.lendoNumero("Digite o primeiro numero");
        double num2 = entrada.lendoNumero("Digite o segundo numero");

        processarOpcao(num1,num2,opcao);

    }

    private void processarOpcao(double num1, double num2, int opcao) {

        if (opcao == 0) {
            menu.exibirMensagem("Operação cancelada pelo usuario.");
            return;

        }
        try {
            Calculos operacao = Calculos.opera(opcao);

            double resultado = operacao.calculo(num1,  num2);
            menu.exibirResultado(num1, num2, operacao, resultado);

            operacoesRealizadas++;

        } catch (IllegalArgumentException e) {
            menu.exibirMensagem("Opcao invalida! escolha uma operacao no menu.");

        } catch (ArithmeticException e) {
            menu.exibirMensagem(e.getMessage());

        }
    }


    private void finalizar() {

        menu.exibirMensagem("Operacao finalizada");
        System.out.println("Total de operacoes: " + operacoesRealizadas);

        entrada.close();
    }
}

