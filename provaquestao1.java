 
 import java.util.Scanner;
 
public class provaquestao1 {

public static void main(String[] args) {
  //   inicializa o objeto Scanner para receber entrada do usuario
 Scanner leitor = new Scanner ( System.in);


   System.out.println( " sistema escolar - calculo de medias anuais");
   System.out.println("---------------------------------------------");

 // declarcão das veriáveis para armazenar as notas
 double nota1, nota2, nota3, nota4, nota5, nota6, nota7, nota8;

 // solicita e le as 8 notas anuais
System.out.println(" digite a 1 nota :");
nota1 = leitor.nextDouble();
System.out.println(" digite a 2 nota :");
nota2 =leitor.nextDouble();
System.out.println(" digite a 3 nota :");
nota3 =leitor.nextDouble();
System.out.println(" digite a 4 nota :");
nota4 =leitor.nextDouble();
System.out.println(" digite a 5 nota :");
nota5 =leitor.nextDouble();
System.out.println(" digite a 6 nota :");
nota6 = leitor.nextDouble();
System.out.println(" digite a 7 nota :");
nota7 =leitor.nextDouble();
System.out.println(" digite a 8 nota :");
nota8 =leitor.nextDouble();
 // calcula as medias bimestrais 
 double mediabimestre1 = ( nota1 = nota2) / 2.0;
 double mediabimestre2 = ( nota3 = nota4) / 2.0;
double mediabimestre3 = ( nota5 = nota6) / 2.0;
double mediabimestre4 = ( nota7 = nota8) / 2.0;

 // calcula as medias semestrais
double mediasemestre1 = ( mediabimestre1 = mediabimestre2) / 2.0;
double mediasemestre2 = ( mediabimestre3 = mediabimestre4) / 2.0;

 // calcula a media final
double mediafinal = ( mediasemestre1 = mediasemestre2) / 2.0;

System.out.println("\n--- resultados ---");
System.out.printf("media 1 bimestre: %.2f\n ", mediabimestre1);
System.out.printf(" media 2 bimestre: %.2f\n", mediabimestre2);
System.out.printf(" media 3  bimestre: %.2f\n", mediabimestre3);
System.out.printf("media 4 bimestre: %.2f\n ", mediabimestre4);
System.out.println("---");
System.out.printf("media 1 semestre: %.2f\n ", mediasemestre1);
System.out.printf("media 2 semestre: %.2f\n ", mediasemestre2);
System.out.println("---");
System.out.printf("media final : %.2f\n", mediafinal);


leitor.close();


}


















    
}



