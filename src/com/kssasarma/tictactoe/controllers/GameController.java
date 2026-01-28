package com.kssasarma.tictactoe.controllers;

import java.util.List;

import com.kssasarma.tictactoe.models.Game;
import com.kssasarma.tictactoe.models.GameStatus;
import com.kssasarma.tictactoe.models.Player;
import com.kssasarma.tictactoe.strategies.winningstrategy.WinningStrategy;

public class GameController {

	public Game createGame(int dimension, List<Player> players, List<WinningStrategy> winningStrategies) {
		return Game.getBuilder().setDimensions(dimension).setPlayers(players).setWinningStrategies(winningStrategies)
				.build();
	}

	public void displayBoard(Game game) {
		game.printBoard();
	}

	public void undo(Game game) {

	}

	public GameStatus getGameStatus(Game game) {
		return game.getStatus();
	}

	public void printWinner(Game game) {

	}

	public void printResult(Game game) {

	}
	
	public void makeMove(Game game) {
		
	}

}
