public class ValidadorLuhn {
    
    public boolean validar(String numero) {
        // Remove todos os espaços
        numero = numero.replace(" ", "");
        
        // Verifica se tem comprimento válido (maior que 1)
        if (numero.length() <= 1) {
            return false;
        }
        
        // Verifica se contém apenas dígitos
        for (int i = 0; i < numero.length(); i++) {
            if (!Character.isDigit(numero.charAt(i))) {
                return false;
            }
        }
        
        int soma = 0;
        boolean dobrar = false;
        
        // Percorre os dígitos da direita para esquerda
        for (int i = numero.length() - 1; i >= 0; i--) {
            int digito = Character.getNumericValue(numero.charAt(i));
            
            if (dobrar) {
                digito = digito * 2;
                
                // Se o resultado for maior que 9, subtrai 9
                if (digito > 9) {
                    digito = digito - 9;
                }
            }
            
            soma = soma + digito;
            dobrar = !dobrar;
        }
        
        // Verifica se a soma é divisível por 10
        return soma % 10 == 0;
    }
}
