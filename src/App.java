// Nome: Luca Barbosa Rodrigues
// Matrícula: 1252211620889

public class App {
    public static int somarArray(int[] numeros) {
    int soma = 0;
    for (int i = 0; i < numeros.length; i++) {
        soma += numeros[i];
    }
    return soma;
}

public static void main(String[] args) {
    int[] valores = {10, 20, 30}; 
    int resultado = somarArray(valores);
    
    System.out.println("Soma: " + resultado); 
}

}