import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Lab05_4 {

    public static void main(String[] args) {

        // สร้าง Frame
        JFrame frame = new JFrame("Progam with JTextArea");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // สร้าง TextArea
        JTextArea textArea = new JTextArea(8, 30);
        textArea.setLineWrap(true);       // ตัดบรรทัดอัตโนมัติ
        textArea.setWrapStyleWord(true);  // ตัดตามคำ

        // ใส่ ScrollBar ให้ TextArea
        JScrollPane scrollPane = new JScrollPane(textArea);

        // สร้างปุ่ม
        JButton button = new JButton("Show message");
        JButton button1 = new JButton("Save");

        // เมื่อกดปุ่ม
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String text = textArea.getText();
                JOptionPane.showMessageDialog(frame, text,
                        "Your message: ", JOptionPane.INFORMATION_MESSAGE);
            }

        });
        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                FileWriter writer = null;
                try {
                    writer = new FileWriter("D:\\message.txt");
                    writer.write(textArea.getText());
                    writer.close();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);

                }



            }
        });

        // จัด Layout
        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(button, BorderLayout.SOUTH);
        frame.add(button1, BorderLayout.BEFORE_FIRST_LINE);

        // แสดงหน้าจอ
        frame.setVisible(true);
    }
}

