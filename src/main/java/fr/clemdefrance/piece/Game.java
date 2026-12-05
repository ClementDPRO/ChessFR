package fr.clemdefrance.piece;

import fr.clemdefrance.Screen.Frame;
import fr.clemdefrance.enu.Piece;

import java.util.Objects;

public class Game {
    public boolean isPieceInCase(String letter, String number) {
        for(Pions pions : Frame.pions) {
            if(Objects.equals(pions.getLetter(), letter) && Objects.equals(pions.getNumber(), number)) {
                return true;
            }
        }
        return false;
    }

    public void update(Pions pions, Case arrive) {
        int pionN = 0;
        String pionL = pions.getLetter();

        int caseN = 0;
        String caseL = arrive.getLetter();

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
                boolean memeColonne = pionL.equals(caseL);

                if (memeColonne) {
                    boolean caseLibre = !isPieceInCase(caseL, String.valueOf(caseN));
                    boolean avance1 = avance == 1 && caseLibre;
                    boolean avance2 = avance == 2 && pionN == pions.getLigneDepart()
                            && caseLibre
                            && !isPieceInCase(caseL, String.valueOf(pionN + dir));

                    if (avance1 || avance2) {
                        pions.moove(String.valueOf(caseN), caseL);
                    }
                }
                break;
            }
            case TOUR:
                break;
        }
    }
}

