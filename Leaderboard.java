import java.util.Arrays;
import java.util.Comparator;
public class Leaderboard {
    public static void rankPlayers(String[] players, int[] scores) {
        Integer[] index = new Integer[players.length];
        for (int i = 0; i < players.length; i++) {
            index[i] = i;
        }
        Arrays.sort(index, new Comparator<Integer>() {
            public int compare(Integer a, Integer b) {
                if (scores[a] != scores[b]) {
                    return Integer.compare(scores[b], scores[a]);
                }
                return players[a].compareToIgnoreCase(players[b]);
            }
        });
        System.out.println("Leaderboard:");
        for(int i = 0; i < index.length; i++) {
            int k = index[i];
            System.out.println(players[k] + " - " + scores[k]);
        }
    }
    public static void main(String[] args) {
        String[] players = {"john", "Alice", "BOB", "David"};
        int[] scores = {90, 100, 90, 80};
        rankPlayers(players, scores);
    }
}
