import java.util.*;



public class UsaFormas {

  private static Scanner scan = new Scanner(System.in);



  public static void main(String args[]) {

    int opcao;



    do {

      System.out.println("\n--- MENU DE FORMAS GEOMÉTRICAS ---");

      System.out.println("1. Testar Retângulo");

      System.out.println("2. Testar Triângulo");

      System.out.println("3. Testar Circunferência");

      System.out.println("0. Sair");

      System.out.print("Escolha uma opção: ");

      opcao = scan.nextInt();



      switch (opcao) {

        case 1:

          testarRetangulo();

          break;

        case 2:

          testarTriangulo();

          break;

        case 3:

          testarCircunferencia();

          break;

        case 0:

          System.out.println("Encerrando o programa...");

          break;

        default:

          System.out.println("Opção inválida!");

      }

    } while (opcao != 0);

  }



  // Método específico para a rotina do Retângulo

  public static void testarRetangulo() {

    float b, a;

    System.out.print("\nDigite a base do retangulo: ");

    b = scan.nextFloat();

    System.out.print("Digite a altura do retangulo: ");

    a = scan.nextFloat();

    Retangulo q = new Retangulo(b, a);

    q.mostra();

  }



  // Método específico para a rotina do Triângulo

  public static void testarTriangulo() {

    float b, a;

    System.out.print("\nDigite a base do triangulo: ");

    b = scan.nextFloat();

    System.out.print("Digite a altura do triangulo: ");

    a = scan.nextFloat();

    Triangulo t = new Triangulo(b, a);

    t.mostra();

  }

  public static void testarCircunferencia() {

    float r;

    System.out.print("\nDigite o raio da circunferencia: ");

    r = scan.nextFloat();

    Circunferencia c = new Circunferencia(r);

    c.mostra();

  }

}