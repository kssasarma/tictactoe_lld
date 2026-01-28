package com.kssasarma.tictactoe;

import java.util.List;
import java.util.Scanner;

import com.kssasarma.tictactoe.controllers.GameController;
import com.kssasarma.tictactoe.models.Bot;
import com.kssasarma.tictactoe.models.Game;
import com.kssasarma.tictactoe.models.GameStatus;
import com.kssasarma.tictactoe.models.Player;
import com.kssasarma.tictactoe.models.PlayerType;
import com.kssasarma.tictactoe.models.Symbol;
import com.kssasarma.tictactoe.strategies.winningstrategy.OrderOneColumnWinningStrategy;
import com.kssasarma.tictactoe.strategies.winningstrategy.OrderOneDiagonalWinningStrategy;
import com.kssasarma.tictactoe.strategies.winningstrategy.OrderOneRowWinningStrategy;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		GameController gameController = new GameController();

		Game game = gameController.createGame(3,
				List.of(new Player("Satya", new Symbol('X'), PlayerType.HUMAN),
						new Bot("Surya", new Symbol('O'), PlayerType.HUMAN)),
				List.of(new OrderOneColumnWinningStrategy(), new OrderOneDiagonalWinningStrategy(),
						new OrderOneRowWinningStrategy()));

		while (gameController.getGameStatus(game).equals(GameStatus.IN_PROGRESS)) {

			gameController.displayBoard(game);

			System.out.println("Do you want to undo? (Y/N");

			String input = sc.next();

			if (input.equals("Y")) {
				gameController.undo(game);
			} else {
				gameController.makeMove(game);
			}
		}
		gameController.printResult(game);

		// close the scanner
		sc.close();
	}

}
