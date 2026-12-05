package fr.clemdefrance.piece;

import java.util.HashMap;

public class Plate {
	public static final HashMap<String, Integer> co = new HashMap<>();

	private static final int BOARD_X = 4;
	private static final int BOARD_Y = 103;
	private static final double CELL_W = 117.0;
	private static final double CELL_H = 102.0;

	public static final int PIECE_W = 64;
	public static final int PIECE_H = 80;

	static {
		for (int i = 0; i < 8; i++) {
			co.put(String.valueOf((char) ('A' + i)), (int) (BOARD_X + i * CELL_W));
			co.put(String.valueOf(i + 1),            (int) (BOARD_Y + i * CELL_H));
		}

	}

	public static int getX(String letter) { return co.get(letter); }
	public static int getY(String number) { return co.get(number); }

	public static int centerX(String letter, int w) {
		return (int) (getX(letter) + (CELL_W - w) / 2);
	}
	public static int centerY(String number, int h) {
		return (int) (getY(number) + (CELL_H - h) / 2);
	}

	public static double getCellH() { return CELL_H; }
	public static double getCellW() { return CELL_W; }
	public static int getBoardX()   { return BOARD_X; }
	public static int getBoardY()   { return BOARD_Y; }
}