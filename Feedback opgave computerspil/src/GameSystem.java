import java.util.ArrayList;
import java.util.List;

public class GameSystem {

    private static int gameCount = 0;
    private static int playerCount = 0;

    List<Player> players = new ArrayList<>();
    List<Game> games = new ArrayList<>();

    public void addGame(Game game) {
        games.add(game);
        gameCount++;
    }

    public void addPlayer(Player player) {
        players.add(player);
        playerCount++;
    }

    public void displayAllGames() {
        for (Game game : games) {
            game.displayDetails();
        }
    }

    public void displayAllPlayers() {
        for (Player player : players) {
            player.displayDetails();
        }
    }

    public void updatePlayerScore(int playerId, double newScore) {
        for (Player player : players) {
            if (player.getPlayerId() == playerId) {
                player.setScore(newScore);
            }
        }
    }

    public String findGameById(int gameId) {
        for (Game game : games) {
            if (game.getGame() == gameId) {
                return game.getTitle();
            }
        }
        return "";
    }

    public String findPlayerById(int playerId) {
        for (Player player : players) {
            if (player.getPlayerId() == playerId) {
                return player.getPlayerName();
            }
        }
        return "";
    }
}