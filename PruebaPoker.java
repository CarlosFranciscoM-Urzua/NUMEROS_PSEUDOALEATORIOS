/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pseudoaleatorios;

import static pseudoaleatorios.MediosCuadrados.hashCuadrado;

/**
 *
 * @author CARLOS URZUA
 */
public class PruebaPoker {
    public final int DIFERENTES = -1;
    public final int PAREJA = 0;
    public final int DOS_PAREJAS = 1;
    public final int TRIO = 2;
    public final int PAREJA_TRIO = 3;
    public final int ESCALERA = 4;
    public final int IGUALES = 5;
    public final int DOS_TRIOS = 6;
    
    //private int descomponer (){}
    public int poker(long k){
        int n = (int)Math.log10(k) + 1;
        boolean trio = false, pareja = false;
        boolean iguales = true;
        int[] digitos = new int[n];
        //int[] digitos = new int[5];        
        //int menosRestrictivo = -1;
        //int[] rep = new int [10];
        
        /*if (n > 5) {
            k = (int)(k/Math.pow(10,  n - 5));
        }*/
    
        for (int i = digitos.length - 1; i >= 0; i--) {
            digitos[i] = (int)(k % 10);
            k = (int)(k / 10.0);
        }
        
        
        //IGUALES
        for (int i = 1; i < digitos.length; i++) {
            if (digitos[i] != digitos[i - 1]) {
                iguales = false;
                break;
            }
        }
        
        if (iguales) return this.IGUALES;
        
        //DIFERENTES
        iguales = false;
        for (int i = 0; i < digitos.length; i++) {
            for (int j = i + 1; j < digitos.length; j++) {
                if (digitos[i] == digitos[j]) {
                    iguales = true;
                    break;
                }
            }
        }
        
        if (!iguales) {
            return this.DIFERENTES;
        }
        
        //ESCALERA
        int gap = digitos[1] - digitos[0];
        iguales = true;
        for (int i = 1; i < digitos.length; i++) {
            if (digitos[i] - digitos[i - 1] == gap) {
                iguales = false;
                break;
            }
        }
        
        if (iguales) return this.ESCALERA;
        
        //DOS PAREJAS IGUALES
        for (int i = 0; i < digitos.length; i++) {
            for (int j = i + 1; j < digitos.length; j++) {
                for (int l = j + 1; l < digitos.length; l++) {
                    for (int m = l + 1; m < digitos.length; m++) {
                        if (digitos[i] == digitos[j] && digitos[i] == digitos[l] && digitos[i] == digitos[m]) {
                            return this.DOS_PAREJAS;
                        } 
                    }
                }
            }
        }
        
        //TRIO
        for (int i = 0; i < digitos.length; i++) {
            for (int j = i + 1; j < digitos.length; j++) {
                for (int l = j + 1; l < digitos.length; l++) {
                   if (digitos[i] == digitos[j] && digitos[i] == digitos[l]) {
                        //return this.TRIO;
                        //menosRestrictivo = this.TRIO;
                        trio = true;
                        
                        digitos[i] = -1;
                        digitos[j] = -2;
                        digitos[l] = -3;
                    } 
                }
            }
        }
        
        //PAREJA
        for (int i = 0; i < digitos.length; i++) {
            for (int j = i + 1; j < digitos.length; j++) {
                if (digitos[i] == digitos[j]) {
                    //return this.PAREJA;
                    //menosRestrictivo = this.PAREJA;
                    pareja = true;
                    
                    digitos[i] = -1;
                    digitos[j] = -2;
                }
            }
        }
        
        //DOS PAREJAS y TRIO_PAREJA
        if (trio && pareja) {
            return this.PAREJA_TRIO;
        }
        for (int i = 0; i < digitos.length; i++) {
            for (int j = i + 1; j < digitos.length; j++) {
                if (digitos[i] == digitos[j]) {
                    /*iguales = true;
                    digitos[i] = -1;
                    digitos[j] = -2;*/
                    if (pareja) {
                        return this.DOS_PAREJAS;
                    } /*if (trio) {
                        return this.PAREJA_TRIO;
                    }*/
                }
            }
        }
        
        if (pareja) return this.PAREJA;
        if (trio) return this.TRIO;
        
        for (int i = 0; i < digitos.length; i++) {
            for (int j = i + 1; j < digitos.length; j++) {
                for (int l = j + 1; l < digitos.length; l++) {
                   if (digitos[i] == digitos[j] && digitos[i] == digitos[l]) {
                        return this.DOS_TRIOS;
                    } 
                }
            }
        }
        
        return this.DIFERENTES;
        
        /*for (int i = 0; i < digitos.length; i++) {
            for (int j = i + 1; j < digitos.length; j++) {
                if (iguales && digitos[i] == digitos[j]) {
                    return this.DOS_PAREJAS;
                } //else if (menosRestrictivo != 0) return menosRestrictivo;
                else return menosRestrictivo;                
            }
        }*/
        
        //TRIO + PAREJA
        //iguales = false;
        /*for (int i = 0; i < digitos.length; i++) {
            for (int j = i + 1; j < digitos.length; j++) {
                for (int l = j + 1; l < digitos.length; l++) {
                   if (iguales && digitos[i] == digitos[j] && digitos[i] == digitos[l]) {
                        return this.PAREJA_TRIO;*/
                        /*iguales = true;
                        menosRestrictivo = this.TRIO;
                        digitos[i] = -1;
                        digitos[j] = -2;
                        digitos[l] = -3;*/
                   /* } else return menosRestrictivo;
                }
            }
        }*/
        
        /*for (int i = 0; i < digitos.length; i++) {
            for (int j = i + 1; j < digitos.length; j++) {
                if (digitos[i] == digitos[j]) {
                    //iguales = true;
                    return this.PAREJA_TRIO;
                    //menosRestrictivo = this.PAREJA;
                }
            }
        }*/
    }
    
    public static void main(String[] args) {
        PruebaPoker p = new PruebaPoker();
        long key = 678912;
        int poker;
        int n = 500;
        //long sum = 0;
        int[] results = {0,0,0,0,0,0,0,0};
        //int[] test = new int[100];
        //System.out.println(hashCuadrado(key));
        for (int i = 0; i < n; i++) {
            key = hashCuadrado(key);
            poker = p.poker(key);
            results [poker + 1] ++;
            /*if (i < test.length) {
                test[i] = poker;
            }  */          
            System.out.println(key + "  " + poker);
            //sum += poker;
        }
        //System.out.println("VALOR DE LA PRUEBA ENTRE -100 Y 500, RECUERDESE QUE ENTRE MENOR VALOR, MAYOR ALEATORIEDAD: " + sum);
        System.out.println("\n\n\nRESULTADOS");
        System.out.println((100 * results[0]/(float)n) + "% CON DIGITOS DIFERENTES");
        System.out.println((100 * results[1]/(float)n) + "% CON UNA PAREJA");
        System.out.println((100 * results[2]/(float)n) + "% CON DOS PAREJAS");
        System.out.println((100 * results[3]/(float)n) + "% CON UNA TERCIA");
        System.out.println((100 * results[4]/(float)n) + "% CON UNA PAREJA Y UNA TERCIA");
        System.out.println((100 * results[5]/(float)n) + "% CON ESCALERA");
        System.out.println((100 * results[6]/(float)n) + "% CON TODOS LOS DIGITOS IGUALES");
        System.out.println((100 * results[7]/(float)n) + "% CON DOS TERCIAS");
        
        
        
        
        /*ChiCuadradoB chi = new ChiCuadradoB(6,100);
        boolean aprobado = chi.testChiCuadrado(test);
        System.out.println("\n\nSegun la distribucion Chi Cuadrado, es un generador con suficiente aleatoriedad: " + aprobado);
*/
    }
}
