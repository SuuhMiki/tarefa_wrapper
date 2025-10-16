import java.util.Scanner;

public class WrapperExample {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Lendo valor inteiro
        System.out.print("Digite um número inteiro: ");
        int valorPrimitivo = scanner.nextInt();
        
        // Conversão para wrapper
        Integer valorWrapper = Integer.valueOf(valorPrimitivo);
        
        // Exibindo os valores
        System.out.println("Valor primitivo (int): " + valorPrimitivo);
        System.out.println("Valor wrapper (Integer): " + valorWrapper);
        System.out.println("Tipo da variável primitiva: " + int.class.getSimpleName());
        System.out.println("Tipo da variável wrapper: " + valorWrapper.getClass().getSimpleName());
        
        // Demonstrando algumas operações com wrapper
        System.out.println("Valor máximo do Integer: " + Integer.MAX_VALUE);
        System.out.println("Valor mínimo do Integer: " + Integer.MIN_VALUE);
        
        scanner.close();
    }
}