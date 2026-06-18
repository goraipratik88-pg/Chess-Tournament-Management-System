import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TournamentManager manager = new TournamentManager();
        while (true) {

            System.out.println("\n===== CHESS TOURNAMENT MANAGEMENT SYSTEM =====");

            System.out.println("1. Register Player");
            System.out.println("2. View Players");
            System.out.println("3. Search Player");
            System.out.println("4. Update Player");
            System.out.println("5. Remove Player");
            System.out.println("6. Generate Pairings");
            System.out.println("7. Tournament Statistics");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            switch (choice) {

                case 1:

                    System.out.print("Enter Player ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Rating: ");
                    int rating = sc.nextInt();

                    manager.registerPlayer(
                            new Player(id, name, rating)
                    );

                    break;
                case 2:

                    manager.viewPlayers();
                    break;

                case 3:

                    System.out.print("Enter Player ID: ");
                    int searchId = sc.nextInt();

                    manager.searchPlayer(searchId);

                    break;

                case 4:

                    System.out.print("Enter Player ID: ");
                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Rating: ");
                    int newRating = sc.nextInt();
                    manager.updatePlayer(
                            updateId,
                            newName,
                            newRating
                    );

                    break;
                case 5:

                    System.out.print("Enter Player ID: ");
                    int removeId = sc.nextInt();

                    manager.removePlayer(removeId);

                    break;

                case 6:

                    manager.generatePairings();

                    break;

                case 7:

                    manager.tournamentStatistics();

                    break;
                case 8:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
            }
}   }   }
