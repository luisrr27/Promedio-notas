import java.util.Scanner;

public class PromedioNotas {

    // Función con parámetros y retorno
    public static double calcularPromedio(double nota1, double nota2, double nota3) {
        double promedio = (nota1 + nota2 + nota3) / 3;
        return promedio;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir datos al usuario
        System.out.print("Ingrese la nota 1: ");
        double n1 = sc.nextDouble();

        System.out.print("Ingrese la nota 2: ");
        double n2 = sc.nextDouble();

        System.out.print("Ingrese la nota 3: ");
        double n3 = sc.nextDouble();

        // Llamada a la función
        double resultado = calcularPromedio(n1, n2, n3);

        // Mostrar resultado
        System.out.println("El promedio es: " + resultado);
    }
}