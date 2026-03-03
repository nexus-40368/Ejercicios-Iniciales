/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package es.educastur.lte40368.ejemplosprincipales2025;

import java.util.Scanner;

/**
 *
 * @author 1dawd18
 */
public class EjemplosPrincipales2025 {

    public static void main(String[] args) {
        /*concatena2Frases();
        int a=longitudFrase("hola soy yo");
        System.out.println(a);
        eliminaBlancos();
        matematicas();
        logicaCondicional();
        int a=longitudFrase2("hola mundo ");
        System.out.println(a+ " Caracteres");*/
        //pruebaBucles();
        //bulcesAnidados();
        dibujaPiramides();
        System.out.println("\n\n\n\t\t\tFIN DE MAIN DE JAVA");
    }

    public static void concatena2Frases() {
        Scanner sc = new Scanner(System.in);
        String frase1, frase2 = new String();
        System.out.println("Teclea una frase 1");
        frase1 = sc.nextLine();
        System.out.println("Teclea la frase 2");
        frase2 = sc.nextLine();
        frase1 = frase1.concat(" ");
        frase2 = frase1.concat(frase2);
        System.out.println("\n\nLa frase tecleada es:");
        System.out.println(frase2);
    }

    public static void longitudFrase() {
        Scanner sc = new Scanner(System.in);
        String frase = new String();
        System.out.println("Teclea la frase");
        frase = sc.nextLine();
        System.out.println("La cantidad de caracteres es:"
                + frase.length());
    }

    public static int longitudFrase2(String frase) {
        int longitud = 0;
        longitud = frase.length();
        return longitud;

    }

    public static void eliminaBlancos() {
        Scanner sc = new Scanner(System.in);
        String frase = new String();
        System.out.println("Teclea la frase");
        frase = sc.nextLine();
        frase = frase.trim();
        System.out.println("La frase sin blancos es:"
                + frase);
    }

    public static void logicaCondicional() {
        Scanner sc = new Scanner(System.in);
        //determinar si un nÃºmero es positivo o negativo
        int num = 0;
        System.out.println("Teclea un nÃºmero:");
        num = sc.nextInt();
        if (num >= 0) {
            System.out.println(num + " Es positivo");
        } else {
            System.out.println(num + " Es negativo");
        }
        //Determinar si un numero es par o impar
        System.out.println("ahora vamos a ver si es par o impar");

        if (num % 2 == 0) {
            System.out.println(num + " Es par");
        } else {
            System.out.println(num + " Es impar");
        }
        //Convertir un di­a de la semana en numero a String
        int dia = 0;
        String nombreDia;
        System.out.println("Teclea un dÃ­a de la semana: ");
        dia = sc.nextInt();
        switch (dia) {
            case 1:
                nombreDia = "Lunes";
                break;
            case 2:
                nombreDia = "Martes";
                break;
            case 3:
                nombreDia = "Miercoles";
                break;
            case 4:
                nombreDia = "Jueves";
                break;
            case 5:
                nombreDia = "Viernes";
                break;
            case 6:
                nombreDia = "Sabado";
                break;
            case 7:
                nombreDia = "Domingo";
                break;
            default:
                nombreDia = "Di­a invalido";
                break;
        }
        System.out.println("El di­a " + dia + " corresponde a: " + nombreDia);
    }

    public static void pruebaBucles() {
        System.out.println("Con bucle FOR: ");
        for (int i = 0; i <= 100; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\nMetodo while");
        int i = 1;
        while (i <= 10) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println("\nMetodo do while");
        i = 20;
        do {
            System.out.print(i + " ");
            i--;
        } while ((i >= 1));
        Scanner sc = new Scanner(System.in);
        System.out.println("\nTeclea el numero de vueltas ");
        int vueltas = sc.nextInt();
        System.out.println("Numeros desde 1 hasta " + vueltas);
        for (i = 1; i <= vueltas; i++) {
            System.out.print(i + " vuelta ");
        }
        for (i = vueltas; i < 0; i--) {
            System.out.println("Nuemeros del" + vueltas + " hasta 1");
        }
        System.out.println("\nPares e Impares desde 0-1 hasta " + vueltas);
        System.out.println("Impares");
        for (i = 1; i <= vueltas; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println("\nPares");
        for (i = 0; i <= vueltas; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println("\nPares y impares con el metodo while");
        System.out.println("Impares");
        i = 1;
        while (i <= vueltas) {
            System.out.print(i + " ");
            i += 2;
        }
        System.out.println("\nPares");
        i = 2;
        while (i <= vueltas) {
            System.out.print(i + " ");
            i += 2;
        }
        System.out.println("\nPares e impares con do while");
        System.out.println("Pares");
        i = 2;
        do {
            System.out.print(i + " ");
            i += 2;
        } while (i <= vueltas);
        System.out.println("\nImpares");
        i = 1;
        do {
            System.out.print(i + " ");
            i += 2;
        } while (i <= vueltas);
    }

    public static void bulcesAnidados() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Teclea un numero de filas \"*\":");
        int filas = sc.nextInt();
        System.out.println("Teclea un numero de columnas \"*\":");
        int columnas = sc.nextInt();
        for (int i = 1; i <= filas; i++) {
            for (int j = 1; j <= columnas; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("Bucles anidados con while");
        int i = 1;
        while (i <= filas) {
            int j = 1;
            while (j <= columnas) {
                System.out.print("*");
                j++;
            }
            System.out.println();
            i++;
        }
        System.out.println("Bucles anidados con do while");
        i = 1;
        do {
            int j = 1;
            do {
                System.out.print("*");
                j++;
            } while (j <= columnas);
            System.out.println();
            i++;
        } while (i <= filas);
    }

    public static void dibujaPiramides() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Teclea un numero de altura \"*\":");
        int altura = sc.nextInt();
        int blancos = altura - 1;
        int asteriscos = 1;
        for (int a = 1; a <= altura; a++) {
            for (int bla = 1; bla <= blancos; bla++) {
                System.out.print(" ");
            }
            for (int ast = 1; ast <= asteriscos; ast++) {
                System.out.print("*");
            }
            System.out.println("");
            blancos--;
            asteriscos += 2;
        }
        blancos = 1;
        asteriscos -= 4;
        for (int a = 1; a <= altura; a++) {
            for (int bla = 1; bla <= blancos; bla++) {
                System.out.print(" ");
            }
            for (int ast = 1; ast <= asteriscos; ast++) {
                System.out.print("*");
            }
            System.out.println("");
            blancos++;
            asteriscos -= 2;
        }
        System.out.println("Rombo con while");
        blancos = altura - 1;
        asteriscos = 1;
        int a = 1;
        while (a <= altura) {
            int b = 1;
            while (b <= blancos) {
                System.out.print(" ");
                b++;
            }
            int ast = 1;
            while (ast <= asteriscos) {
                System.out.print("*");
                ast++;
            }
            System.out.println();
            blancos--;
            asteriscos += 2;
            a++;
        }
        blancos = 1;
        asteriscos -= 4;
        a = 1;
        while (a <= altura) {
            int b = 1;
            while (b <= blancos) {
                System.out.print(" ");
                b++;
            }
            int ast = 1;
            while (ast <= asteriscos) {
                System.out.print("*");
                ast++;
            }
            System.out.println();
            blancos++;
            asteriscos -= 2;
            a++;
        }

    }

}
