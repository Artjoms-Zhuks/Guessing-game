package com.example.guessing_game;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class javaController {

    private String botNumber="";
    private final Map<String, PlayerStats> leaderBoard = new HashMap<>();

    public javaController() {
        generateNewNumber();
    }
//Create a random number
    private void generateNewNumber() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++)
            {
                sb.append(random.nextInt(10));
            }
        this.botNumber = sb.toString();

        //For testing GameLogicTest.java
        //this.botNumber="1234";

        System.out.println("Random number: " + botNumber);
    }

//Checking if the numbers from the user and the program match
    @GetMapping("/playerNumber")
    public Map<String, Object> checkGuess(@RequestParam String playerNumber, @RequestParam String name) {
        int pCounts = 0, mCounts = 0;
        boolean[] botUsed = new boolean[4], playerUsed = new boolean[4];

        for (int i = 0; i < 4; i++) {
            if (playerNumber.charAt(i) == botNumber.charAt(i)) {
                pCounts++; botUsed[i] = playerUsed[i] = true;
            }
        }
        for (int i = 0; i < 4; i++) {
            if (!playerUsed[i]) {
                for (int j = 0; j < 4; j++) {
                    if (!botUsed[j] && playerNumber.charAt(i) == botNumber.charAt(j)) {
                        mCounts++; botUsed[j] = true; break;
                    }
                }
            }
        }

        Map<String, Object> response = new HashMap<>();
        response.put("p", pCounts);
        response.put("m", mCounts);
        response.put("won", pCounts == 4);
        return response;
    }

    @PostMapping("/save")
    public void saveResult(@RequestParam String name, @RequestParam int tries, @RequestParam boolean won) {
        PlayerStats stats = leaderBoard.getOrDefault(name, new PlayerStats(name));
        if (won) {
            stats.addWin(tries);//Add info in the leader board
        }
        leaderBoard.put(name, stats);
        generateNewNumber(); //Create a random number for the new game
    }

    @GetMapping("/leaderboard")
    public List<PlayerStats> getLeaders() {
        List<PlayerStats> list = new ArrayList<>(leaderBoard.values());
        list.sort((a, b) -> Integer.compare(b.wins, a.wins)); //Sorting
        return list;
    }

    // Класс для статистики
    static class PlayerStats {
        public String name;
        public int wins = 0;
        public double totalTries = 0;
        public int gamesPlayed = 0;

        public PlayerStats(String name) { this.name = name; }
        public void addWin(int tries) {
            this.wins++;
            this.totalTries += tries;
            this.gamesPlayed++;
        }
        public double getAvgTries() {
            return gamesPlayed == 0 ? 0 : Math.round((totalTries / gamesPlayed) * 10.0) / 10.0;
        }
    }
}