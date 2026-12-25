package com.example.a20243006961_assignment2;

public class Player {
    private String playerName;
    private int playerAvatar; // drawable resource id
    private int playerScore;

    public Player(String name, int avatar, int score) {
        playerName = name;
        playerAvatar = avatar;
        playerScore = score;
    }

    public String getPlayerName() { return playerName; }
    public int getPlayerAvatar() { return playerAvatar; }
    public int getPlayerScore() { return playerScore; }
}
