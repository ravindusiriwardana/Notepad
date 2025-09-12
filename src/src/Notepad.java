import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Notepad extends JFrame {
    private JTextArea textArea;
    private JMenuBar menuBar;

    public Notepad() {
        setTitle("Simple Notepad");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane);

        menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        createFileMenu();
        createEditMenu();
        createHelpMenu();

        setVisible(true);
    }

    private void createFileMenu() {
        JMenu fileMenu = new JMenu("File");
        JMenuItem newFile = new JMenuItem("New");
        JMenuItem openFile = new JMenuItem("Open");
        JMenuItem saveFile = new JMenuItem("Save");
        JMenuItem exit = new JMenuItem("Exit");

        newFile.addActionListener(e -> textArea.setText(""));

        openFile.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                    textArea.read(br, null);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            }
        });

        saveFile.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                    textArea.write(bw);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            }
        });

        exit.addActionListener(e -> System.exit(0));

        fileMenu.add(newFile);
        fileMenu.add(openFile);
        fileMenu.add(saveFile);
        fileMenu.addSeparator();
        fileMenu.add(exit);
        menuBar.add(fileMenu);
    }

    private void createEditMenu() {
        JMenu editMenu = new JMenu("Edit");
        JMenuItem cut = new JMenuItem("Cut");
        JMenuItem copy = new JMenuItem("Copy");
        JMenuItem paste = new JMenuItem("Paste");
        JMenuItem font = new JMenuItem("Font");
        JMenuItem color = new JMenuItem("Color");

        cut.addActionListener(e -> textArea.cut());
        copy.addActionListener(e -> textArea.copy());
        paste.addActionListener(e -> textArea.paste());

        font.addActionListener(e -> textArea.setFont(new Font("Serif", Font.PLAIN, 16)));

        color.addActionListener(e -> {
            Color c = JColorChooser.showDialog(this, "Choose Text Color", textArea.getForeground());
            if (c != null) textArea.setForeground(c);
        });

        editMenu.add(cut);
        editMenu.add(copy);
        editMenu.add(paste);
        editMenu.addSeparator();
        editMenu.add(font);
        editMenu.add(color);

        menuBar.add(editMenu);
    }

    private void createHelpMenu() {
        JMenu helpMenu = new JMenu("Help");
        JMenuItem about = new JMenuItem("About");

        about.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Name: S.A.R.D. Siriwardhana\nID: IT22186560",
                "About",
                JOptionPane.INFORMATION_MESSAGE
        ));

        helpMenu.add(about);
        menuBar.add(helpMenu);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Notepad::new);
    }
}