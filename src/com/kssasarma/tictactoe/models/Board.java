package com.kssasarma.tictactoe.models;

import java.util.ArrayList;
import java.util.List;

public class Board {

    private int dimension;

    private List<List<Cell>> board;

    public Board(int dimension) {
        this.dimension = dimension;
        // An Array list to hold another array list of cells
        this.board = new ArrayList<>();
        for (int i = 0; i < dimension; ++i) {
            // Add the arraylist of cells to the board
            this.board.add(new ArrayList<>());
            for (int j = 0; j < dimension; ++j) {
                // now generate all the cells and add it to the board
                this.board.get(i).add(new Cell(i, j));
            }
        }
    }

    public int getDimension() {
        return dimension;
    }

    public List<List<Cell>> getBoard() {
        return board;
    }

    public void setDimension(int dimension) {
        this.dimension = dimension;
    }

    public void setBoard(List<List<Cell>> board) {
        this.board = board;
    }

    public void printBoard() {
        for (List<Cell> row : board) {
            System.out.print("|");
            for (Cell cell : row) {
                cell.displayCell();
            }
            System.out.println();
        }

    }

}
