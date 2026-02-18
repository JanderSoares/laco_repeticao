public class Main {
    public static void main(String[] args) {
        //Somar todos os números de 0 a 10
        int soma=0;
        for(int i=1;i<=10;i=i+1){
            soma=soma+i;
        }
        System.out.println("O valor da soma dos números de 1 a 10 é "+soma);

        //Imprimir todos os números de 0 a 10
        int j=0;
        while(j<=10){
            System.out.println(j);
            j++;
        }
        int k=0;
        do{
            System.out.println(k);
            k++;
        }while(k<=10);
    }
}
