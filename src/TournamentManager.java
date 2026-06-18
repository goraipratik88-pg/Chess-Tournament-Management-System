import java.util.ArrayList;
public class TournamentManager {
    private ArrayList<Player> players = new ArrayList<>();

    public void registerPlayer(Player player) {

        for (Player p : players) {

            if (p.getId() == player.getId()) {
                System.out.println("Player ID already exists!");
                return;
            }
        }

        players.add(player);
        System.out.println("Player Registered Successfully!");
    }
    public void viewPlayers() {

        if (players.isEmpty()) {
            System.out.println("No Players Registered.");
            return;
        }

        for (Player p : players) {
            System.out.println(p);
        }
    }

    public void searchPlayer(int id) {

        for (Player p : players) {

            if (p.getId() == id) {
                System.out.println("Player Found:");
                System.out.println(p);
                return;
            }
        }
        System.out.println("Player Not Found.");
    }

    public void removePlayer(int id) {

        for (Player p : players) {

            if (p.getId() == id) {

                players.remove(p);

                System.out.println("Player Removed Successfully!");
                return;
            }
        }

        System.out.println("Player Not Found.");
    }
    public void updatePlayer(int id, String newName, int newRating) {

        for (Player p : players) {

            if (p.getId() == id) {

                p.setName(newName);
                p.setRating(newRating);

                System.out.println("Player Updated Successfully!");
                return;
            }
        }

        System.out.println("Player Not Found.");
    }
    public void generatePairings() {

        if (players.size() < 2) {

            System.out.println("Not enough players.");
            return;
        }

        System.out.println("\n===== TOURNAMENT PAIRINGS =====");

        for (int i = 0; i < players.size() - 1; i += 2) {

            System.out.println(
                    players.get(i).getName()
                            + " VS "
                            + players.get(i + 1).getName()
            );
        }
        if (players.size() % 2 != 0) {

            System.out.println(
                    players.get(players.size() - 1).getName()
                            + " gets a BYE."
            );
        }
    }

    public void tournamentStatistics() {

        System.out.println("\nTotal Players Registered: " + players.size());
    }
}
