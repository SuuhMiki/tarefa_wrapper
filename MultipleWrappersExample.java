import java.util.Scanner;

public class MultipleWrappersExample {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Demonstração de Tipos Primitivos e Wrappers ===\n");
        
        // Exemplo com int -> Integer
        System.out.print("Digite um número inteiro: ");
        int intPrimitivo = scanner.nextInt();
        Integer intWrapper = Integer.valueOf(intPrimitivo); // Conversão explícita
        
        System.out.println("Primitivo int: " + intPrimitivo);
        System.out.println("Wrapper Integer: " + intWrapper);
        System.out.println();
        
        // Exemplo com double -> Double
        System.out.print("Digite um número decimal: ");
        double doublePrimitivo = scanner.nextDouble();
        Double doubleWrapper = Double.valueOf(doublePrimitivo); // Conversão explícita
        
        System.out.println("Primitivo double: " + doublePrimitivo);
        System.out.println("Wrapper Double: " + doubleWrapper);
        System.out.println();
        
        // Exemplo com boolean -> Boolean
        System.out.print("Digite true ou false: ");
        boolean booleanPrimitivo = scanner.nextBoolean();
        Boolean booleanWrapper = Boolean.valueOf(booleanPrimitivo); // Conversão explícita
        
        System.out.println("Primitivo boolean: " + booleanPrimitivo);
        System.out.println("Wrapper Boolean: " + booleanWrapper);
        System.out.println();
        
        // Demonstrando autoboxing (conversão automática)
        System.out.println("=== Autoboxing (Conversão automática) ===");
        Integer autoboxed = intPrimitivo; // Autoboxing - conversão automática
        int unboxed = intWrapper; // Unboxing - conversão automática
        
        System.out.println("Autoboxing - int para Integer: " + autoboxed);
        System.out.println("Unboxing - Integer para int: " + unboxed);
        
        // Mostrando métodos úteis das classes wrapper
        System.out.println("\n=== Métodos úteis das classes Wrapper ===");
        System.out.println("Integer.parseInt(\"123\"): " + Integer.parseInt("123"));
        System.out.println("Double.parseDouble(\"45.67\"): " + Double.parseDouble("45.67"));
        System.out.println("Boolean.parseBoolean(\"true\"): " + Boolean.parseBoolean("true"));
        
        scanner.close();
    }
}