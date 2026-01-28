package com.kssasarma.tictactoe.models;

public class Cell {

    private int row;
    private int column;

    private CellState cellState;

    private Player player;

    public void setRow(int row) {
        this.row = row;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    public void setCellState(CellState cellState) {
        this.cellState = cellState;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public CellState getCellState() {
        return cellState;
    }

    public Player getPlayer() {
        return player;
    }

    public Cell(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public void displayCell() {
        if (getCellState().equals(CellState.EMPTY)) {
            System.out.print(" - |");
        } else {
            System.out.print(" " + getPlayer().getSymbol().getaChar() + " |");
        }
    }
}
