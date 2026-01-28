package com.kssasarma.tictactoe.models;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.kssasarma.tictactoe.strategies.winningstrategy.WinningStrategy;

public class Game {

	// The game board
	private Board board;

	// List of moves played in the game
	private List<Move> moves;

	// List of players
	private List<Player> players;

	// For storing current player index
	private int currentMovePlayerIndex;

	// strategies to decide winner
	private List<WinningStrategy> winningStrategies;

	// Enum to store the status of the game
	private GameStatus status;

	// To store the winner of the game
	private Player winner;

	public List<WinningStrategy> getWinningStrategies() {
		return winningStrategies;
	}

	public Board getBoard() {
		return board;
	}

	public List<Move> getMoves() {
		return moves;
	}

	public List<Player> getPlayers() {
		return players;
	}

	public int getCurrentMovePlayerIndex() {
		return currentMovePlayerIndex;
	}

	public GameStatus getStatus() {
		return status;
	}

	public Player getWinner() {
		return winner;
	}

	private Game(int dimension, List<Player> players, List<WinningStrategy> winningStrategies) {
		this.moves = new ArrayList<>();
		this.board = new Board(dimension);
		this.players = players;
		this.currentMovePlayerIndex = -1;
		this.winningStrategies = winningStrategies;
		this.status = GameStatus.IN_PROGRESS;
		this.winner = null;
	}

	public static Builder getBuilder() {
		return new Builder();
	}

	public static class Builder {
		public int dimension;
		public List<Player> players;
		public List<WinningStrategy> winningStrategies;

		private Builder() {

		}

		public Builder setDimensions(int dimension) {
			this.setDimensions(dimension);
			return this;
		}

		public Builder setPlayers(List<Player> players) {
			this.players = players;
			return this;
		}

		public Builder setWinningStrategies(List<WinningStrategy> winningStrategies) {
			this.setWinningStrategies(winningStrategies);
			return this;
		}

		private boolean valid() {
			int botcount = 0;
			if (this.players.size() < 2 || this.players.size() != this.dimension - 1) {
				return false;
			}
			for (Player player : this.players) {
				if (player.getPlayerType().equals(PlayerType.BOT)) {
					botcount++;
				}
			}
			if (botcount >= 2) {
				return false;
			}

			Set<Character> existingSymbols = new HashSet<>();

			for (Player player : this.players) {
				char currentPlayerSymbol = player.getSymbol().getaChar();
				if (existingSymbols.contains(currentPlayerSymbol)) {
					return false;
				}
				existingSymbols.add(currentPlayerSymbol);
			}
			return true;
		}

		public Game build() {
			if (!valid()) {
				throw new RuntimeException("Invalid params for the game");
			}
			return new Game(dimension, players, winningStrategies);
		}

	}

	public void printBoard() {
		board.printBoard();
	}

	public void printResult() {
		if (status.equals(GameStatus.ENDED)) {
			System.out.println("Game has ended");
		} else {
			System.out.println("Game is draw");
		}
	}

	public boolean validateMove(Cell cell) {

		int row = cell.getRow();
		int column = cell.getColumn();

		if (row < 0 || row >= board.getDimension() || column < 0 || column >= board.getDimension()) {
			return false;
		}

		return board.getBoard().get(row).get(column).getCellState().equals(CellState.EMPTY);
	}

	public void makeMove(Game game) {
		Player currentPlayer = players.get(currentMovePlayerIndex);

		Cell proposedCell = currentPlayer.makeMove();
		if (validateMove(proposedCell)) {
			Cell cellinBoard = board.getBoard().get(proposedCell.getRow()).get(proposedCell.getColumn());
			cellinBoard.setCellState(CellState.FILLED);
			cellinBoard.setPlayer(currentPlayer);
			Move move = new Move(currentPlayer, cellinBoard);
			moves.add(move);

			for (WinningStrategy winningStrategy : winningStrategies) {
				if (winningStrategy.checkWinner(board, move)) {
					status = GameStatus.ENDED;
					winner = currentPlayer;
					return;
				}
			}
			if (moves.size() == board.getDimension() * board.getDimension()) {
				status = GameStatus.DRAW;
				return;
			}

			currentMovePlayerIndex += 1;

			currentMovePlayerIndex %= players.size();

		} else {
			throw new RuntimeException("Invalid Move, Try again ");
		}

	}

}
