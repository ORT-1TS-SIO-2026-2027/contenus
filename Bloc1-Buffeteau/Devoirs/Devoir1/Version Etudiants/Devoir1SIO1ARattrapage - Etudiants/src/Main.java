void main() {
    Scanner scanner = new Scanner(System.in);
    int choix;
    do
    {
        do
        {
            System.out.println("1 - Rectangle creux");
            System.out.println("2 - Places de parking");
            System.out.println("0 - Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
        } while (choix > 3);
        switch (choix) {
            case 0:
                System.out.println("Fin du programme");
                break;
            case 1:
                // À vous de jouer

                break;
            case 2:
                // À vous de jouer

                break;
        }

    }while (choix != 0);
}

