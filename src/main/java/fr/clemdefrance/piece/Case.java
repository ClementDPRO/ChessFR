package fr.clemdefrance.piece;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class Case extends JPanel implements MouseListener {
    private String letter;
    private String number;
    private Plate plate;

    private static Game game;

    public static String caseCible = null;

    private final int taillew = 117;
    private final int tailleh = 102;

    public Case(String name, String letter, String number, Plate plate) {
        this.letter = letter;
        this.number = number;
        this.plate = plate;

        this.setName(name);
        this.addMouseListener(this);
        this.setOpaque(false);
        this.setLayout(null);

        setBounds(Plate.getX(letter), Plate.getY(number), taillew, tailleh);
        setPreferredSize(new Dimension(taillew, tailleh));
    }

    public String getCaseName() {
        return letter + number;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (Pions.getSelectionne() == null) {
            return;
        }

        caseCible = letter + number;
        game.update(Pions.getSelectionne(), this);

        System.out.println("Pion " + Pions.caseSelectionnee + " -> case " + caseCible);
    }

    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}

    public String getNumber() {
        return number;
    }

    public String getLetter() {
        return letter;
    }


    static {
         game = new Game();
    }
}