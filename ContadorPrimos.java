package ejercicio9;

import java.util.Scanner;

public class ContadorPrimos {
	    
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        
	        // Leer los dos números
	        int num1 = scanner.nextInt();
	        int num2 = scanner.nextInt();
	        
	        // Asegurar que num1 sea el menor y num2 el mayor
	        int inicio = Math.min(num1, num2);
	        int fin = Math.max(num1, num2);
	        
	        // Validar que los números estén en el rango permitido
	        if (inicio < 2 || fin > 20000) {
	            System.out.println("Error: Los números deben estar entre 2 y 20000");
	            return;
	        }
	        
	        // Contar números primos en el intervalo
	        int contador = 0;
	        for (int i = inicio; i <= fin; i++) {
	            if (esPrimo(i)) {
	                contador++;
	            }
	        }
	        
	        // Mostrar resultado
	        System.out.println(contador);
	        
	        scanner.close();
	    }
	    
	    /**
	     * Determina si un número es primo
	     * @param n Número a evaluar
	     * @return true si es primo, false en caso contrario
	     */
	    public static boolean esPrimo(int n) {
	        if (n < 2) return false;
	        if (n == 2) return true;
	        if (n % 2 == 0) return false;
	        
	        // Optimización: solo verificamos hasta la raíz cuadrada
	        for (int i = 3; i * i <= n; i += 2) {
	            if (n % i == 0) {
	                return false;
	            }
	        }
	        return true;
	    }
	}
