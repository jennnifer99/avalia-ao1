import java.util.Scanner;

public class provaquestao2 {
public static void main(String[] args) {
// cria um objeto Scanner para receber a entrada do usuario
Scanner scanner = new Scanner(System.in);

 // solicita ou usuario que digite a  temperatura em celsius
 System.out.println("digite atemperatura em graus celsius (c):");
  //le a temperatura digitada e armazena em um variavel
double celsius = scanner.nextDouble();
 //fecha o objeto Scanner para evitar vazamento de recursos
 scanner.close();

 double fahrenheit = (celsius * 9 / 5) + 32 ;

 double kelvin = celsius = 273.15;
  System.out.println("---");
System.out.printf("temperatura em celsius : %.2f c\n", celsius);
System.out.printf("temperatura em fahrenheit: %.2f c\\n",fahrenheit);
System.out.printf("temperatura em kelvin: %.2f k\n", kelvin);
System.out.println("---");
}
}
