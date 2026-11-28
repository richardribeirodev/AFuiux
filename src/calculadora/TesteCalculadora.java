package calculadora;

public class TesteCalculadora {

    private static Calculadora calculadora = new Calculadora();

   static void testar(String nome, int a, int b, String op, String esperado) {
        String obtido = calculadora.calc(a, b, op);
        System.out.println("Teste: " + nome);
        System.out.println("Entrada: " + a + " " + op + " " + b);
        System.out.println("Esperado: " + esperado);
        System.out.println("Obtido: " + obtido);
        if (esperado.equals(obtido)) {
            System.out.println("Resultado: OK!!");
        } else {
            System.out.println("Resultado: FALHA!!");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        testar("soma", 10, 5, "+", "15");
        testar("subtracao", 10, 5, "-", "5");
        testar("multiplicacao", 10, 5, "*", "50");
        testar("divisao", 10, 5, "/", "2");
        testar("divisao por zero", 10, 0, "/", "Divisão inválida!!");
        testar("operacao invalida", 10, 5, "%", "Operacao inválida!!");
    }
}