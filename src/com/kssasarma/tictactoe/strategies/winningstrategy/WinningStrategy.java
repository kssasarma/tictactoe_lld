package com.kssasarma.tictactoe.strategies.winningstrategy;

import com.kssasarma.tictactoe.models.Board;
import com.kssasarma.tictactoe.models.Move;

public interface WinningStrategy {

    boolean checkWinner(Board board, Move lastMove);

}
