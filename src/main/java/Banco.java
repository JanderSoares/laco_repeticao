import java.util.Scanner;

public class Banco {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int opcao=0;
        do{
            System.out.println("     Menu     ");
            System.out.println("1. Ver saldo");
            System.out.println("2. PIX");
            System.out.println("3. Fazer depósito");
            System.out.println("4. Sair");
            System.out.print("Digite a opção desejada: ");
            opcao=sc.nextInt();
            if(opcao==1){
                System.out.println("Seu saldo é R$100,00");
            }else if(opcao==2){
                System.out.println("PIX enviado com sucesso.");
            }else if(opcao==3){
                System.out.println("Depósito enviado com suceeso.");
            }else if(opcao==4){
                System.out.println("Finalizando operações.");
            }
        }while(opcao!=4);
    }
}
