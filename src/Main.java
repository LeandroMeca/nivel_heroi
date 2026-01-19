import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        int nivel = 0;
        String nomeHeroi;

        Scanner sc = new Scanner(System.in);



        while (true){
            System.out.println("Digite o nome do herói ");
            nomeHeroi = sc.next();

            System.out.println("Digite o nível do herói ");
            nivel = sc.nextInt();


            if(nivel<1000){
                System.out.println("O Herói de nome " +nomeHeroi+ " está no nível de Ferro \n");
            } else if (nivel>1000 && nivel<2001) {
                System.out.println("O Herói de nome " +nomeHeroi+ " está no nível de Bronze \n");
            } else if (nivel>2000 && nivel<5001) {
                System.out.println("O Herói de nome " +nomeHeroi+ " está no nível de Plata \n");
            } else if (nivel>5000 && nivel<7001) {
                System.out.println("O Herói de nome " +nomeHeroi+ " está no nível de Ouro \n");
            } else if (nivel>7000 && nivel<8001) {
                System.out.println("O Herói de nome " +nomeHeroi+ " está no nível de Platina \n");
            } else if (nivel>8000 && nivel<9001) {
                System.out.println("O Herói de nome " +nomeHeroi+ " está no nível de Ascendente \n");
            } else if (nivel>9000 && nivel<10001) {
                System.out.println("O Herói de nome " +nomeHeroi+ " está no nível de Imortal \n");
            } else if (nivel>10000) {
                System.out.println("O Herói de nome " + nomeHeroi + " está no nível de Radiante \n");
            }

        }

    }
}