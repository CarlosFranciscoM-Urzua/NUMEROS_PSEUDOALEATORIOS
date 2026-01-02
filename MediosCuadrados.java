/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pseudoaleatorios;

/**
 *
 * @author CARLOS URZUA
 */
public class MediosCuadrados {
    static int digitosReq = 6;
    public static long hashCuadrado(long clave){
        
        long cuadrado = clave * clave;
        int digitosCuad = (int) (2* Math.log10(clave)) + 1;
        
        int i = (int)((digitosCuad - digitosReq) / 2.0) + 1;
        //System.out.println(cuadrado + "  " + digitosCuad + "  " + i);
        cuadrado = (int)(cuadrado / Math.pow(10, i));
        return cuadrado % ((long) Math.pow(10, digitosReq));
        
    }
    
    public static void main(String[] args) {
        long key = 123456;
        //System.out.println(hashCuadrado(key));
        for (int i = 0; i < 1000; i++) {
            
            System.out.println(hashCuadrado(key));
            key = hashCuadrado(key);
        }
    }
}
