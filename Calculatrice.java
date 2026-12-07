package Application;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.*;

public class Calculatrice {
	private static double nombre1 = 0;
	private static double nombre2 = 0;
	private static String operateur = "";
	private final static String[] touches = { "C", "7", "8", "9", "+", "4", "5", "6", "-", "1", "2", "3", "/",  "*", "0",
			"=" };

	public static void main(String[] args) {
		var fenetre = new JFrame("Ma calculatrice");

		fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fenetre.setLocationRelativeTo(null);

		var txtSaisie = new JTextField(15);
		txtSaisie.setEditable(false);

		var pnlZoneSaisie = new JPanel();
		var pnlChiffire = new JPanel();

		pnlChiffire.setLayout(new GridLayout(5, 4));
		pnlZoneSaisie.add(txtSaisie);

		for (var libelleBouton : touches) {
			var btnChiffre = new JButton(libelleBouton);
			pnlChiffire.add(btnChiffre);

			btnChiffre.addActionListener(_ -> {

				switch (libelleBouton) {
					case "C" -> txtSaisie.setText("");
					case "+", "*", "/", "-" -> {
						nombre1 = Double.parseDouble(txtSaisie.getText());
						operateur = libelleBouton;
						txtSaisie.setText("");

					}
					
					case "=" -> {
						nombre2 = Double.parseDouble(txtSaisie.getText());
						double resultat = switch (operateur) {
							case "+" -> nombre1 + nombre2;
							case "*" -> nombre1 * nombre2;
							case "-" -> nombre1 - nombre2;
							case "/" -> nombre1 / nombre2;
							default -> 0;
						};
	
						txtSaisie.setText(String.valueOf(resultat));
					}
	
					default -> txtSaisie.setText(txtSaisie.getText() + libelleBouton);
					}

			});
		}

		fenetre.add(pnlZoneSaisie, BorderLayout.NORTH);
		fenetre.add(pnlChiffire, BorderLayout.SOUTH);
		fenetre.pack();
		fenetre.setVisible(true);

	}
}