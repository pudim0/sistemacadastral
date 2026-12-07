package src;

public class CpfValidator {
    public static boolean validar(String cpf) {
        // Implementação da validação do CPF
        cpf = cpf.replace(".", "").replace("-", "");

        // CPF precisa ter exatamente 11 dígitos
        if (cpf.length() != 11) {
            return false;
        }
        if (!cpf.matches("\\d{11}")) {
            return false;
        }
        if (cpf.matches("(\\d)\\1{10}")) { // Verifica se todos os dígitos são iguais
            return false;
        }
        int soma = 0;

        // Calcula o primeiro dígito verificador
        for (int i = 0; i < 9; i++) {
            soma += Character.getNumericValue(cpf.charAt(i)) * (10 - i);
        }

        int resto = soma % 11;
        int digito1;
        if (resto < 2) {
            digito1 = 0;
        } else {
            digito1 = 11 - resto;
        }
        // verifica se o primeiro dígito verificador está correto
        if (digito1 != Character.getNumericValue(cpf.charAt(9))) {
            return false;
        }

        soma = 0;
        // Calcula o segundo dígito verificador
        for (int i = 0; i < 10; i++) {
            soma += Character.getNumericValue(cpf.charAt(i)) * (11 - i);
        }

        resto = soma % 11;
        int digito2;
        if (resto < 2) {
            digito2 = 0;
        } else {
            digito2 = 11 - resto;
        }
        // verifica se o segundo dígito verificador está correto
        return digito2 == Character.getNumericValue(cpf.charAt(10));
    }
    public static String normalizar(String cpf) {
    return cpf.replaceAll("\\D", "");
}
}
