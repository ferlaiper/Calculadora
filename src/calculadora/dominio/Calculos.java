package calculadora.dominio;


public enum Calculos {
    SOMA("Soma", '+') {
        @Override
        public double calculo(double numero1, double numero2) {

            return numero1 + numero2;
        }
    },
    SUBTRACAO("Subtração", '-') {
        @Override
        public double calculo(double numero1, double numero2) {

            return numero1 - numero2;
        }
    },
    MULTIPLICACAO("Multiplicação", '*') {
        @Override
        public double calculo(double numero1, double numero2) {

            return numero1 * numero2;
        }
    },
    DIVISAO("Divisão", '/') {
        @Override
        public double calculo(double numero1, double numero2) {

            if (numero2 == 0)
                throw new ArithmeticException("Divisão por zero");

            return numero1 / numero2;
        }
    };
    private final String tipo;
    private final char simbolo;


    public abstract double calculo(double numero1, double numero2);


    public String getTipo() {
        return tipo;
    }

    public char getSimbolo() {
        return simbolo;
    }
    public static Calculos opera (int opera ){
        Calculos [] operacao = values();
        if (opera >= 1 && opera <= operacao.length){
        return  operacao[opera - 1];
        }
   throw new IllegalArgumentException("Indice de operacao invalido: "+ opera);
    }

    Calculos(String tipo, char simbolo) {
        this.tipo = tipo;
        this.simbolo = simbolo;
    }


}

