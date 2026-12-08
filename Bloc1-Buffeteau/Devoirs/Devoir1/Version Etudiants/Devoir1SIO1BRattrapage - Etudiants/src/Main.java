import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        int choix = 0;
        do
        {
            do
            {
                System.out.println("1 : Jeu du craps");
                System.out.println("2 : Parc d'attractions");
                System.out.println("0 : Quitter le programme");
                System.out.print("Votre choix : ");
                choix = input.nextInt();
            }while(choix < 0 || choix > 2);

            switch(choix)
            {
                case 1 :
                    // À vous de jouer

                    break;
                case 2 :
                    // À vous de jouer

                    break;
                case 0 :
                    System.out.println("FIN DU PROGRAMME");
                    break;
            }
        }while(choix!=0);
    }
}