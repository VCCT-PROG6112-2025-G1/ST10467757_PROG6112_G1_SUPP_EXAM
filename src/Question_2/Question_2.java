package Question_2;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Question_2 
{
    JFrame frame = new JFrame("Hospital Operations");
    JLabel label = new JLabel("Operation Results:");
    String[] options = {"Total operations for year 1", "Total operations for year 2"};
    JComboBox<String> comboBox  = new JComboBox<>(options);
    JButton btnProcess = new JButton("PROCESS");
    JButton btnSave = new JButton("SAVE DATA");
    JTextArea output = new JTextArea();
    
    JMenuBar menuBar = new JMenuBar();
    JMenu fileMenu = new JMenu("File");
    JMenuItem exitItem = new JMenuItem("Exit");
    
    public Question_2() 
    {
        frame.setLayout(new FlowLayout());
        
        frame.add(label, FlowLayout.LEFT);
        frame.add(comboBox);
        frame.add(btnProcess, FlowLayout.CENTER);
        frame.add(btnSave, FlowLayout.CENTER);
        frame.add(output);
        fileMenu.add(exitItem);
        frame.setJMenuBar(menuBar);

        output.setPreferredSize(new Dimension(450, 100));
        
        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem processItem = new JMenuItem("Process");
        JMenuItem saveItem = new JMenuItem("Save Data");
        JMenuItem clearItem = new JMenuItem("Clear");
        
        toolsMenu.add(processItem);
        toolsMenu.add(saveItem);
        toolsMenu.add(clearItem);
        
        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        
        exitItem.addActionListener(e -> System.exit(0));

        processItem.addActionListener(e -> {
            output.setText("\nProcessing data...");
            output.append("\nData processed successfully.");
        });

        saveItem.addActionListener(e -> {
            output.append("\nSaving data to file...");
            
        });
        
        //CLEAR TEXTFIELD
        clearItem.addActionListener(e -> output.setText(""));
        
        //Event handlers
        btnProcess.addActionListener(e -> 
        {
            try (PrintWriter pw = new PrintWriter(new FileWriter("data.txt"))) 
            {
                pw.println("300, 150, 700");
                pw.println("250, 200, 600");
                output.setText("Sequential data written successfully to data.txt");
            } 
            catch (IOException ex) 
            {
                output.setText("Error: " + ex.getMessage());
            }
        });

        btnSave.addActionListener(e -> 
        {
            output.append("SAVE button clicked");
        });

        //Settings
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

}

