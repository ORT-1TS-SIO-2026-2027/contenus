import java.util.Scanner;

public class Menu
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int choix;
        do
        {
            do
            {
                System.out.println("1 - Exercice 1");
                System.out.println("2 - Exercice 2");
                System.out.println("3 - Exercice 3");
                System.out.println("0 - Quitter");
                System.out.print("Votre choix : ");
                choix = scanner.nextInt();
            } while (choix > 3);

            switch (choix)
            {
                case 0:
                    System.out.println("Fin du programme");
                    break;
                case 1:

                    // À vous de jouer


                    break;
                case 2:
                    String[][] employes = new String[8][3];
                    // À vous de jouer



                    break;
                case 3:
                    String[][] tabCandidats = new String[3][2];
                    String[][] tabBureaux = new String[5][2];
                    String[][] tabResultats = new String[15][3];
                    int choixExo3;

                    // À vous de jouer

                    do
                    {
                        do {
                            System.out.println("1 - Nombre de voix pour un candidat");
                            System.out.println("2 - Vainqueur");
                            System.out.println("0 - Menu principal");
                            System.out.print("Votre choix : ");
                            choixExo3 = scanner.nextInt();
                        } while (choixExo3 < 0 || choixExo3 > 3);
                        switch (choixExo3)
                        {
                            case 0:
                                break;
                            case 1:

                                // À vous de jouer

                                break;
                            case 2:

                                // À vous de jouer

                                break;
                        }
                    }while (choixExo3 != 0);

                    break;
            }
        }while (choix != 0);
    }

    public static void remplirTableauExo2(String[][] desEmployes)
    {
        desEmployes[0][0] = "Fortin";
        desEmployes[0][1] = "Info";
        desEmployes[0][2] = "3455.98";

        desEmployes[1][0] = "Alison";
        desEmployes[1][1] = "Prod";
        desEmployes[1][2] = "1821.41";

        desEmployes[2][0] = "Garnier";
        desEmployes[2][1] = "Prod";
        desEmployes[2][2] = "2986.67";

        desEmployes[3][0] = "Texier";
        desEmployes[3][1] = "Compta";
        desEmployes[3][2] = "2100.56";

        desEmployes[4][0] = "Boli";
        desEmployes[4][1] = "Prod";
        desEmployes[4][2] = "2619.40";

        desEmployes[5][0] = "Fritz";
        desEmployes[5][1] = "Compta";
        desEmployes[5][2] = "2538.12";

        desEmployes[6][0] = "Joubert";
        desEmployes[6][1] = "Info";
        desEmployes[6][2] = "3156.09";

        desEmployes[7][0] = "Bignot";
        desEmployes[7][1] = "Compta";
        desEmployes[7][2] = "12781.94";
    }

    public static void remplirTableauxExo3(String[][] candidats,String[][] bureaux,String[][] resultats)
    {
        candidats[0][0] = "1";
        candidats[0][1] = "Fortin";
        candidats[1][0] = "2";
        candidats[1][1] = "Alison";
        candidats[2][0] = "3";
        candidats[2][1] = "Garnier";

        bureaux[0][0] = "1";
        bureaux[0][1] = "Bureau n°1";
        bureaux[1][0] = "2";
        bureaux[1][1] = "Bureau n°2";
        bureaux[2][0] = "3";
        bureaux[2][1] = "Bureau n°3";
        bureaux[3][0] = "4";
        bureaux[3][1] = "Bureau n°4";
        bureaux[4][0] = "5";
        bureaux[4][1] = "Bureau n°5";

        // Pour le candidat n°1
        resultats[0][0] = "1";
        resultats[0][1] = "1";
        resultats[0][2] = "12";
        resultats[1][0] = "1";
        resultats[1][1] = "2";
        resultats[1][2] = "54";
        resultats[2][0] = "1";
        resultats[2][1] = "3";
        resultats[2][2] = "17";
        resultats[3][0] = "1";
        resultats[3][1] = "4";
        resultats[3][2] = "24";
        resultats[4][0] = "1";
        resultats[4][1] = "5";
        resultats[4][2] = "33";

        // Pour le candidat n°2
        resultats[5][0] = "2";
        resultats[5][1] = "1";
        resultats[5][2] = "8";
        resultats[6][0] = "2";
        resultats[6][1] = "2";
        resultats[6][2] = "67";
        resultats[7][0] = "2";
        resultats[7][1] = "3";
        resultats[7][2] = "23";
        resultats[8][0] = "2";
        resultats[8][1] = "4";
        resultats[8][2] = "15";
        resultats[9][0] = "2";
        resultats[9][1] = "5";
        resultats[9][2] = "45";

        // Pour le candidat n°3
        resultats[10][0] = "3";
        resultats[10][1] = "1";
        resultats[10][2] = "18";
        resultats[11][0] = "3";
        resultats[11][1] = "2";
        resultats[11][2] = "31";
        resultats[12][0] = "3";
        resultats[12][1] = "3";
        resultats[12][2] = "12";
        resultats[13][0] = "3";
        resultats[13][1] = "4";
        resultats[13][2] = "46";
        resultats[14][0] = "3";
        resultats[14][1] = "5";
        resultats[14][2] = "27";
    }

}
