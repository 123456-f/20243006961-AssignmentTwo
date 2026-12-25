package com.example.a20243006961_assignment2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Leaderboard {
    private static Leaderboard instance;
    private ArrayList<Player> playerList;
    private static final int MAX_LEADERBOARD_SIZE = 5;

    private Leaderboard() {
        playerList = new ArrayList<>();
    }

    public static Leaderboard getInstance() {
        if (instance == null) {
            instance = new Leaderboard();
        }
        return instance;
    }

    public void updateLeaderboard(Player newPlayer) {
        playerList.add(newPlayer);
        // 按分数降序排序
        Collections.sort(playerList, new Comparator<Player>() {
            @Override
            public int compare(Player p1, Player p2) {
                return Integer.compare(p2.getPlayerScore(), p1.getPlayerScore());
            }
        });
        // 只保留前 5
        if (playerList.size() > MAX_LEADERBOARD_SIZE) {
            playerList.remove(playerList.size() - 1);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return playerList;
    }
}