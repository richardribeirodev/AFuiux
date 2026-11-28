package calculadora;

public class Calculadora {

    private static final String erroDiv = "Divisão inválida!!";
    private static final String erroOper = "Operacao inválida!!";

    public String calc(int a, int b, String op) {
        if (op == null) {
            return erroOper;
        }

        switch (op) {
            case "+":
                return String.valueOf(a + b);
            case "-":
                return String.valueOf(a - b);
            case "*":
                return String.valueOf(a * b);
            case "/":
                return dividir(a, b);
            default:
                return erroOper;
        }
    }


    private String dividir(int a, int b) {
        if (b == 0) {
            return erroDiv;
        }
        return String.valueOf(a / b);
    }

    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        System.out.println(calculadora.calc(10, 5, "+"));
        System.out.println(calculadora.calc(10, 0, "/"));
    }
}