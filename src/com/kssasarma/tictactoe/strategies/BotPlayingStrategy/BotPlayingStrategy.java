package com.kssasarma.tictactoe.strategies.BotPlayingStrategy;

import com.kssasarma.tictactoe.models.Board;
import com.kssasarma.tictactoe.models.Cell;

public interface BotPlayingStrategy {
    Cell makeMove(Board board);
}
