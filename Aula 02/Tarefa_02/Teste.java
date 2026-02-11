public class Teste {
    
    public static void main(String[] args) {
        ValidadorLuhn validador = new ValidadorLuhn();
        
        // Teste com o número do exemplo (válido)
        String numeroValido = "4539 3195 0343 6467";
        System.out.println("Numero: " + numeroValido);
        System.out.println("E valido? " + validador.validar(numeroValido));
        System.out.println();
        
        // Teste com número inválido
        String numeroInvalido = "8273 1232 7352 0569";
        System.out.println("Numero: " + numeroInvalido);
        System.out.println("E valido? " + validador.validar(numeroInvalido));
        System.out.println();
        
        // Teste com string de comprimento 1
        String numeroCurto = "5";
        System.out.println("Numero: " + numeroCurto);
        System.out.println("E valido? " + validador.validar(numeroCurto));
        System.out.println();
        
        // Teste com caracteres inválidos
        String numeroComLetras = "4539a3195";
        System.out.println("Numero: " + numeroComLetras);
        System.out.println("E valido? " + validador.validar(numeroComLetras));
    }
}
