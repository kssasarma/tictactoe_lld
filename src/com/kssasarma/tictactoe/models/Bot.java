package com.kssasarma.tictactoe.models;

public class Bot extends Player {

	private BotDifficultyLevel botDifficultyLevel;

	public Bot(String name, Symbol symbol, PlayerType playerType) {
		super(name, symbol, playerType);
	}

	public BotDifficultyLevel getBotDifficultyLevel() {
		return botDifficultyLevel;
	}

	public void setBotDifficultyLevel(BotDifficultyLevel botDifficultyLevel) {
		this.botDifficultyLevel = botDifficultyLevel;
	}

	public Bot(String name, Symbol symbol, BotDifficultyLevel botDifficultyLevel) {
		super(name, symbol, PlayerType.BOT);
		this.botDifficultyLevel = botDifficultyLevel;
	}

	public Cell makeMove() {
		return null;
	}

}
