
import java.util.Scanner;

public class hora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escribe la hora ");
        int hora = sc.nextInt();

        
        System.out.println("Escribe los minutos ");
        int minuto = sc.nextInt();


        System.out.println("Escribe la segundos ");
        int segundo = sc.nextInt();

       if (hora ==  23 && minuto == 59 && segundo == 59) {
        hora = 0 ;
        minuto = 0 ;
        segundo = 0 ;

        System.out.println ("La hora es " + hora + "Los minutos son " + minuto + "Los segundos son " + segundo);

       }else if ( minuto == 59 && segundo == 59 ){
        hora++ ;
        minuto = 0 ;
        segundo = 0 ;
        System.out.println ("La hora es " + hora + "Los minutos son " + minuto + "Los segundos son " + segundo);

       } else if (segundo == 59 ){
        
         minuto++ ;
         segundo = 0 ;
         System.out.println ("La hora es " + hora + "Los minutos son " + minuto + "Los segundos son " + segundo);


       }else  {
        segundo++ ; 
        System.out.println ("La hora es " + hora + " Los minutos son " + minuto + "Los segundos son " + segundo);



       }
       

 

       










    }
}
