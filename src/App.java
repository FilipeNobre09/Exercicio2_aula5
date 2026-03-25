// RA: 1261947790
// Aluno: Filipe Emanuel Nobre Santos Nogueira
//Data: 25/03/2026

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
       Scanner scan = new Scanner(System.in);
       System.out.println("Digite a medida do primeiro lado do triângulo");
       float a = scan.nextInt();
       System.out.println("Digite a medida do segundo lado do triângulo");
       float b = scan.nextInt();
       System.out.println("Digite a medida do terceiro lado do triângulo");
       float c = scan.nextInt();
       
       if ((a == b) && (b == c) && (c == a)) {
            System.out.println("Seu triângulo é equilátero.");
       } else if (a!=b || b!=c || c!=a) {
            System.out.println("Seu triangulo é isoceles");
       } else{
        System.out.println("Seu triangulo é escaleno");
       }
       
    }
}
