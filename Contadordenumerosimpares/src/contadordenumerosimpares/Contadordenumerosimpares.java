
package contadordenumerosimpares;
import java.util.Scanner;

public class Contadordenumerosimpares {
   static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese un numero entero positivo: ");
        int limite = sc.nextInt();
        
        int i = 1;
        
        System.out.print("Numeros impares desde 1 hasta " + limite + ":");
        
        do{
            if (i % 2 != 0) {
                System.out.print(i);
            }
            i++;
        }while (i <= limite);
        sc.close();
    }
    
}
