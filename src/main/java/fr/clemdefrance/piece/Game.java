package fr.clemdefrance.piece;

import fr.clemdefrance.Screen.Frame;
import fr.clemdefrance.enu.Piece;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Game {

    public static List<Pions> blackEat = new ArrayList<>();
    public static List<Pions> whiteEat = new ArrayList<>();

    public boolean isPieceInCase(String letter, String number) {
        for (Pions p : Frame.pions) {
            if (Objects.equals(p.getLetter(), letter) && Objects.equals(p.getNumber(), number)) {
                return true;
            }
        }
        return false;
    }

    public static String beforeLetter(String letter) {
        char c = (char) (letter.charAt(0) - 1);
        return (c >= 'A') ? String.valueOf(c) : null;
    }

    public static String afterLetter(String letter) {
        char c = (char) (letter.charAt(0) + 1);
        return (c <= 'H') ? String.valueOf(c) : null;
    }

    public void update(Pions pions, Case arrive) {
        String pionL = pions.getLetter();
        String caseL = arrive.getLetter();
        int pionN;
        int caseN;

        try {
            pionN = Integer.parseInt(pions.getNumber());
            caseN = Integer.parseInt(arrive.getNumber());
        } catch (NumberFormatException e) {
            System.err.println("ERROR: Cannot convert it! " + e);
            return;
        }

        final Piece type = Piece.values()[pions.getType()];

        switch (type) {
            case PION: {
                int dir = pions.getDirection();
                int avance = (caseN - pionN) * dir;
                String caseNum = String.valueOf(caseN);

                if (pionL.equals(caseL)) {
                    boolean caseLibre = !isPieceInCase(caseL, caseNum);
                    boolean avance1 = avance == 1 && caseLibre;
                    boolean avance2 = avance == 2
                            && pionN == pions.getLigneDepart()
                            && caseLibre
                            && !isPieceInCase(caseL, String.valueOf(pionN + dir));

                    if (avance1 || avance2) {
                        pions.moove(caseNum, caseL);
                    }
                    break;
                }

                boolean diagonale = avance == 1
                        && (Objects.equals(caseL, beforeLetter(pionL))
                        || Objects.equals(caseL, afterLetter(pionL)));

                if (diagonale) {
                    Pions cible = Frame.getPieceInCase(caseL, caseNum);

                    if (cible != null && !cible.SameColor(pions)) {
                        cible.destroy();
                        pions.moove(caseNum, caseL);
                    }
                }
                break;
            }
            default:
                break;
        }
    }
}