package TP5;
import javax.swing.*;
import java.io.File;

public class Main1 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Exemple JFileChooser");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JButton bouton = new JButton("Choisir un fichier");

        bouton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();

            int resultat = fileChooser.showOpenDialog(frame);

            if (resultat == JFileChooser.APPROVE_OPTION) {
                File fichier = fileChooser.getSelectedFile();

                JOptionPane.showMessageDialog(
                        frame,
                        "Fichier choisi : " + fichier.getAbsolutePath()
                );
            } else {
                JOptionPane.showMessageDialog(
                        frame,
                        "Aucun fichier choisi"
                );
            }
        });

        frame.add(bouton);
        frame.setVisible(true);
    }
}