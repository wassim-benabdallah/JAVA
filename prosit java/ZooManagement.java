import java.util.Scanner;

public class ZooManagement {

    private int nbrCages = 20;
    private String zooName = "my zoo";

    public static void main(String[] args) {
        ZooManagement app = new ZooManagement();
        app.run();
    }

    private void run() {
        System.out.println(zooName + " comporte " + nbrCages + " cages");

        Scanner scanner = new Scanner(System.in);

        String inputName = "";
        while (true) {
            System.out.print("Entrez le nom du zoo: ");
            inputName = scanner.nextLine().trim();
            if (!inputName.isEmpty()) {
                break;
            }
            System.out.println("Le nom du zoo ne doit pas être vide. Veuillez réessayer.");
        }
        int inputNbr = -1;
        while (true) {
            System.out.print("Entrez le nombre de cages (entier positif): ");
            String line = scanner.nextLine().trim();
            try {
                inputNbr = Integer.parseInt(line);
                if (inputNbr > 0) {
                    break;
                } else {
                    System.out.println("Le nombre de cages doit être un entier positif. Veuillez réessayer.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide. Veuillez entrer un entier positif.");
            }
        }

        this.zooName = inputName;
        this.nbrCages = inputNbr;

        System.out.println(this.zooName + " comporte " + this.nbrCages + " cages");

        scanner.close();
    }
}
