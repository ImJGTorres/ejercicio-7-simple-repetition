/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;

import Modelo.Solution;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.time.StopWatch;

/**
 *
 * @author Gabriel Torres
 */
public class SimpleRepetition {

    public static void main(String[] args) {
        Solution s = new Solution();
        StopWatch tiempo = new StopWatch();
        int x = 1;
        int k = 2;
        System.out.println("\n");
        System.out.println("\nINSTANCIA 1:");
        System.out.println("x: 1");
        System.out.println("k: 2");

        System.out.print("RESULTADO METODO CANDIDO: ");
        tiempo.reset();
        tiempo.start();
        if (s.metodoCandido(x, k)) System.out.println("YES");
        else System.out.println("NO");
        tiempo.stop();
        long mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos \n");

        System.out.print("RESULTADO METODO OPTIMO: ");
        tiempo.reset();
        tiempo.start();
        if (s.metodoOptimo(x, k)) System.out.println("YES");
        else System.out.println("NO");
        tiempo.stop();
        mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos");       
        
        
        x = 9;
        k = 7;
        System.out.println("\n");
        System.out.println("\nINSTANCIA 2:");
        System.out.println("x: 9");
        System.out.println("k: 7");

        System.out.print("RESULTADO METODO CANDIDO: ");
        tiempo.reset();
        tiempo.start();
        if (s.metodoCandido(x, k)) System.out.println("YES");
        else System.out.println("NO");
        tiempo.stop();
        mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos \n");

        System.out.print("RESULTADO METODO OPTIMO: ");
        tiempo.reset();
        tiempo.start();
        if (s.metodoOptimo(x, k)) System.out.println("YES");
        else System.out.println("NO");
        tiempo.stop();
        mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos");
        
        
        x = 999999937;
        k = 1;
        System.out.println("\n");
        System.out.println("\nINSTANCIA 3:");
        System.out.println("x: 999999937");
        System.out.println("k: 1");

        System.out.print("RESULTADO METODO CANDIDO: ");
        tiempo.reset();
        tiempo.start();
        if (s.metodoCandido(x, k)) System.out.println("YES");
        else System.out.println("NO");
        tiempo.stop();
        mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos \n");

        System.out.print("RESULTADO METODO OPTIMO: ");
        tiempo.reset();
        tiempo.start();
        if (s.metodoOptimo(x, k)) System.out.println("YES");
        else System.out.println("NO");
        tiempo.stop();
        mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos");
    }
}
