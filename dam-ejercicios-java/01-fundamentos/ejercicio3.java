
import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Declaracion de variables
       boolean condicion = true;
       int contador = 0;
       int fallados = 0;
       int numero = 0;

        System.out.println("Dime un numero inicial");
        int numeroinicial = sc.nextInt();
        contador++;

        numero = numeroinicial;


        do {
            System.out.println("Dime un numero ");
            int numeroSiguiente = sc.nextInt();
         
            
                if (numeroSiguiente == 0) {
                    condicion = false;
                    
                }else{
                    if(numeroSiguiente <= numero){
                        System.out.println("Fallo, es menor");
                        fallados++;
                        contador++;
                        numero =  numeroSiguiente;
                    }else {
                        contador++;
                        numero = numeroSiguiente;
                    }
                }
            


            
        } while (condicion);
        System.out.println("El total de los numeros introducidos han sido" + contador);
        System.out.println("Numeros fallados " + fallados);

    
    }
}
