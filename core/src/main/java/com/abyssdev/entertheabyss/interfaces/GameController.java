package com.abyssdev.entertheabyss.interfaces;

public interface GameController {
    void isGoal(int direction);

    void connect(int numPlayer);

    void start();

    //cambiar posicion jugador
    void updatePadPosition(int numPlayer, int y);

    //cambiar posicion enemigos
    void updateBallPosition(int x, int y);

    //cambiar cantidad de monedas
    void updateScore(String score);

    void endGame(int winner);

    void backToMenu();
}
