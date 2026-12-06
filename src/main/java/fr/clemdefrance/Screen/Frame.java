package fr.clemdefrance.Screen;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.*;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

import fr.clemdefrance.piece.Case;
import fr.clemdefrance.piece.Pions;
import fr.clemdefrance.piece.Plate;

public class Frame extends JFrame {

	public static final List<Pions> pions = new ArrayList<>();
	public static final List<Case> Cases = new ArrayList<>();
	private static boolean whitePlayer;

	private static final int PION = 0, TOUR = 1, CAVALIER = 2, FOU = 3, REINE = 4, ROI = 5;

	private static final String[] NOMS = {"tour", "cavalier", "fou", "reine", "roi", "fou", "cavalier", "tour"};
	private static final int[] TYPES   = {TOUR, CAVALIER, FOU, REINE, ROI, FOU, CAVALIER, TOUR};

	private final Plate plate = new Plate();

	public Frame(String name) {
		Background bg = new Background("/assets/BackGround.png");
		bg.setLayout(null);

		Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

		this.setTitle(name);
		this.setSize((int) screen.getWidth() / 2, (int) screen.getHeight() - 20);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		this.setContentPane(bg);

		organize(bg);
		SetupCase(bg);

		this.setIconImage(new ImageIcon(getClass().getResource("/Black/cavaliernoir.png")).getImage());
		this.setVisible(true);
	}

	public void organize(Background bg) {
		boolean blancsLignes12 = new Random().nextBoolean();

		whitePlayer = !blancsLignes12;

		creerCamp(bg, true,  blancsLignes12 ? "2" : "7", blancsLignes12 ? "1" : "8");
		creerCamp(bg, false, blancsLignes12 ? "7" : "2", blancsLignes12 ? "8" : "1");

		bg.repaint();
	}

	public static boolean isPlayerWhite() {
		return whitePlayer;
	}

	public static String getPlayerColor() {
		return whitePlayer ? "White" : "Black";
	}

	public static Pions getPieceInCase(String letter, String number) {
			for(Pions pion : pions) {
				if(Objects.equals(pion.getNumber(), number) && Objects.equals(pion.getLetter(), letter)) {
					return pion;
				}
			}

			return null;
	}

	private void creerCamp(Background bg, boolean blanc, String rangPions, String rangPieces) {
		String dossier  = blanc ? "/White/" : "/Black/";
		String suffixe  = blanc ? "blanc" : "noir";
		String couleur  = blanc ? "White" : "Black";

		for (int col = 0; col < 8; col++) {
			String lettre = String.valueOf((char) ('A' + col));

			ajouter(bg, dossier + "pion" + suffixe + ".png", PION, lettre, rangPions,
					"Pion " + lettre + " " + couleur);

			ajouter(bg, dossier + NOMS[col] + suffixe + ".png", TYPES[col], lettre, rangPieces,
					NOMS[col] + " " + lettre + " " + couleur);
		}
	}

	private void ajouter(Background bg, String image, int type, String lettre, String chiffre, String nom) {
		Pions p = new Pions(image, type, lettre, chiffre, plate, nom);
		int t = p.getTaille();

		p.setBounds(Plate.centerX(lettre, t), Plate.centerY(chiffre, t), t, t);
		bg.add(p);
		pions.add(p);

		System.out.println("[Log] add piece! name: " + nom + " | " + lettre + chiffre);
	}

	public void SetupCase(Background bg) {
		for (int col = 0; col < 8; col++) {
			String lettre = String.valueOf((char) ('A' + col));

			for (int row = 1; row <= 8; row++) {
				String chiffre = String.valueOf(row);

				Case cas = new Case(lettre + chiffre, lettre, chiffre, plate);
				Cases.add(cas);
				bg.add(cas);
			}
		}
	}
}