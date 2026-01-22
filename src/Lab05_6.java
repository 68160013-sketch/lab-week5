import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;


public class Lab05_6 {


    public static void main(String[] args) {


        JFrame frame = new JFrame("Save File with JFileChooser");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // ===== สร้าง Menu Bar =====
        JMenuBar menuBar = new JMenuBar();
        // เมนูหลัก
        JMenu menuFile = new JMenu("File");
        // เมนูย่อย
        JMenuItem itemSave = new JMenuItem("Save");
        JMenuItem itemExit = new JMenuItem("Exit");
        // เพิ่มเมนูย่อย
        menuFile.add(itemSave);
        menuFile.addSeparator();
        menuFile.add(itemExit);
        // เพิ่มเมนูหลักเข้า MenuBar
        menuBar.add(menuFile);

        // ตั้งค่า MenuBar ให้ Frame
        frame.setJMenuBar(menuBar);
        // ===== Action ของเมนู =====

        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);


        JButton saveButton = new JButton("Save File");


        itemSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {


                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showSaveDialog(frame);


                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();


                    try {
                        PrintWriter writer = new PrintWriter(file);
                        writer.write(textArea.getText());
                        writer.close();


                        JOptionPane.showMessageDialog(frame,
                                "Save file successfully.");
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame,
                                "Error. Unable to save file.");
                    }
                }
            }
        });
        itemExit.addActionListener(e -> {
            System.exit(0);
        });


        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);



        frame.setVisible(true);
    }
}
