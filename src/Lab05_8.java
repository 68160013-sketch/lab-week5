import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Lab05_8 {

    private static File currentFile = null; // เก็บไฟล์ที่กำลังเปิดใช้งานอยู่

    public static void main(String[] args) {

        JFrame frame = new JFrame("Padungkiat Nontapakunlanan รหัสนิสิต 68160013 เลขที่ n07");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        // --- 2. สร้าง Menu Bar ---
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");

        JMenuItem itemNew = new JMenuItem("New");
        JMenuItem itemOpen = new JMenuItem("Open");
        JMenuItem itemSave = new JMenuItem("Save");
        JMenuItem itemSaveAs = new JMenuItem("Save As");
        JMenuItem itemExit = new JMenuItem("Exit");

        menuFile.add(itemNew);
        menuFile.add(itemOpen);
        menuFile.add(itemSave);
        menuFile.add(itemSaveAs);
        menuFile.addSeparator();
        menuFile.add(itemExit);
        menuBar.add(menuFile);
        frame.setJMenuBar(menuBar);

        // --- 3. ฟังก์ชันการทำงาน (Action Listeners) ---


        itemNew.addActionListener(e -> {
            textArea.setText("");
            currentFile = null;
        });


        itemOpen.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            if (fileChooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                currentFile = fileChooser.getSelectedFile();
                try (BufferedReader reader = new BufferedReader(new FileReader(currentFile))) {
                    textArea.read(reader, null);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "Error opening file");
                }
            }
        });

        // SAVE: บันทึกทับไฟล์เดิม (ถ้าไม่มีไฟล์ให้ไปเรียก Save As)
        itemSave.addActionListener(e -> {
            if (currentFile == null) {
                itemSaveAs.doClick(); // ถ้ายังไม่มีไฟล์ ให้ทำ Save As
            } else {
                saveToFile(frame, textArea, currentFile);
            }
        });

        // SAVE AS: บันทึกไฟล์ใหม่
        itemSaveAs.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            if (fileChooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
                currentFile = fileChooser.getSelectedFile();
                saveToFile(frame, textArea, currentFile);
            }
        });

        // EXIT: ออกจากโปรแกรม
        itemExit.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }

    // Method ช่วยบันทึกข้อมูลลงไฟล์
    private static void saveToFile(JFrame frame, JTextArea textArea, File file) {
        try (PrintWriter writer = new PrintWriter(file)) {
            writer.print(textArea.getText());
            JOptionPane.showMessageDialog(frame, "Saved successfully!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error saving file");
        }
    }
}