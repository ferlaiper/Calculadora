package calculadora.dominio;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EntradaUsuario {
    private final Scanner numero;

    public EntradaUsuario(){
        this.numero = new Scanner(System.in);
    }

    public double lendoNumero(String mensagem){
        while (true){
            try{
                System.out.println(mensagem + ": ");
                double value = numero.nextDouble();
                numero.nextLine();
                return value;
            }catch (InputMismatchException e){
                System.out.println("Digite um numero valido");
            numero.nextLine();
            }
        }
    }
    public int lerOpcao(){
        while (true){
            try{
                System.out.print("Escolha uma opçao: ");
                int valor = numero.nextInt();
                numero.nextLine();
                return valor;
            }catch (InputMismatchException e){
                System.out.print("Digite um numero inteiro: ");
  numero.nextLine();
            }
        }
    }
    public boolean desejaContinuar(){
        System.out.println("deseja continuar a operação?");
        String resposta = numero.nextLine().toUpperCase();
        return resposta.equals("S") || resposta.equals("SIM");
    }
    public void close(){
        numero.close();
    }
}
