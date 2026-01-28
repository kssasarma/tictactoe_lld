package com.kssasarma.tictactoe.strategies.winningstrategy;

import com.kssasarma.tictactoe.models.Board;
import com.kssasarma.tictactoe.models.Move;

public class OrderOneRowWinningStrategy implements WinningStrategy {

    @Override
    public boolean checkWinner(Board board, Move lastMove) {
        return false;
    }

}
