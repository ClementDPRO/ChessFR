package fr.clemdefrance.piece;

import fr.clemdefrance.Screen.Frame;
import fr.clemdefrance.enu.Piece;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class Pions extends JPanel implements MouseListener {

	private Image image;
    private int type;
    private boolean isClick = false;
    private int taille = 100;
    private String letter;
    private String number;
    private Plate plate;

    private int direction;
    private int ligneDepart;

    private static Pions selectionne = null;
    public static String caseSelectionnee = null;

    private boolean white;

    public Pions(String ImagePath, int type, String letter, String number, Plate plate, String name) {
        this.type = type;
        this.letter = letter;
        this.number = number;
        this.plate = plate;
        this.white = ImagePath.contains("/White/");
        this.setName(name);



        this.addMouseListener(this);
        this.setOpaque(false);
        this.setLayout(null);

        java.net.URL url = getClass().getResource(ImagePath);
        if (url == null) {
            throw new IllegalArgumentException("Image Introuvable : " + ImagePath);
        }
        this.image = new ImageIcon(url).getImage();

        setSize(taille, taille);
        setPreferredSize(new Dimension(taille, taille));

        if (type == Piece.PION.ordinal()) {
            ligneDepart = Integer.parseInt(number);
            direction = (ligneDepart == 2) ? 1 : -1;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, taille, taille, this);
    }


	public int getTaille() {
		return taille;
	}


	public String getLetter() {
	    return letter;
	}

	public String getNumber() {
	    return number;
	}

    private void setSelected(boolean value) {
        if (isClick == value) return;

        if (value && isWhite() != Frame.isPlayerWhite()) return;

        isClick = value;

        int nouvelle = value ? 124 : 100;
        int d = (nouvelle - getWidth()) / 2;
        taille = nouvelle;

        setBounds(getX() - d, getY() - d, nouvelle, nouvelle);
        setPreferredSize(new Dimension(nouvelle, nouvelle));

        if (value && getParent() != null) {
            getParent().setComponentZOrder(this, 0);
        }
        repaint();
    }

    public boolean isWhite() {
        return white;
    }

    public boolean isBlack() {
        return !white;
    }

    public boolean SameColor(Pions other) {
        return this.white == other.white || this.isBlack() == other.isBlack();
    }

    ;

    public int getDirection() { return direction; }
    public int getLigneDepart() { return ligneDepart; }

    public void moove(String number, String letter) {
        setSelected(false);
        this.letter = letter;
        this.number = number;
        setLocation(Plate.centerX(letter, taille), Plate.centerY(number, taille));

        selectionne = null;
        caseSelectionnee = null;
        repaint();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (isWhite() != Frame.isPlayerWhite()) {
            if (selectionne != null) {
                for (Case c : Frame.Cases) {
                    if (c.getLetter().equals(letter) && c.getNumber().equals(number)) {
                        c.mouseClicked(e);
                        break;
                    }
                }
            }
            return;
        }

        if (selectionne == this) {
            setSelected(false);
            selectionne = null;
            caseSelectionnee = null;
            return;
        }

        if (selectionne != null) {
            selectionne.setSelected(false);
        }

        selectionne = this;
        setSelected(true);
        caseSelectionnee = letter + number;
    }

    public void destroy() {
        if(selectionne == this) {
            selectionne = null;
            caseSelectionnee = null;
        }

        Frame.pions.remove(this);

        if(isWhite()) {
            Game.whiteEat.add(this);
        } else {
            Game.blackEat.add(this);
        }

        Container parent = getParent();
        if (parent != null) {
            parent.remove(this);
            parent.revalidate();
            parent.repaint();
        }

        removeMouseListener(this);
    }

    public static Pions getSelectionne() {
        return selectionne;
    }

    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}

    public int getType() {
        return type;
    }
}
