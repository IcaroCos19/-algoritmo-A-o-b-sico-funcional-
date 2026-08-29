//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("A* searching");

        GridPanel panel = new GridPanel();
        window.add(panel);

        JPanel controlPanel = new JPanel();
        JButton startButton = new JButton("Iniciar Busca");

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.startSearchAnimation();

                startButton.setEnabled(false);
            }
        });

        controlPanel.add(startButton);
        window.add(controlPanel, BorderLayout.SOUTH);



        window.pack();

        window.setLocationRelativeTo(null);
        window.setResizable(true);
        window.setVisible(true);



    }
}