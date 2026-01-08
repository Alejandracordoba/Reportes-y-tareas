/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// Tareas.java (entry point)
// MainForm.java
// MainForm.java

package gui;

import com.formdev.flatlaf.FlatLightLaf;
import model.Tarea;
import excel.ExcelExporter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MainForm {
    public static void run() {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        JFrame frame = new JFrame("Registro de Tareas");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setMinimumSize(new Dimension(600, 400));
        frame.setLocationRelativeTo(null);

        // Panel externo con fondo gris
        JPanel outerPanel = new JPanel(new GridBagLayout());
        outerPanel.setBackground(new Color(230, 230, 230));

        // Panel interno blanco con bordes redondeados
        JPanel innerPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2.dispose();
            }
        };
        innerPanel.setOpaque(false);
        innerPanel.setBackground(Color.WHITE);
        innerPanel.setBorder(new EmptyBorder(30, 40, 30, 40)); // padding

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        Font fuenteGrande = new Font("SansSerif", Font.PLAIN, 20);

        // Helper: etiqueta derecha
        gbc.anchor = GridBagConstraints.EAST;

        JLabel fechaLabel = new JLabel("Fecha:");
        fechaLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy = 0;
        innerPanel.add(fechaLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        JTextField fechaField = new JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        fechaField.setFont(fuenteGrande);
        gbc.gridx = 1;
        innerPanel.add(fechaField, gbc);

        gbc.anchor = GridBagConstraints.EAST;
        JLabel areaLabel = new JLabel("Área:");
        areaLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        innerPanel.add(areaLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        JTextField areaField = new JTextField();
        areaField.setFont(fuenteGrande);
        gbc.gridx = 1;
        innerPanel.add(areaField, gbc);

        gbc.anchor = GridBagConstraints.EAST;
        JLabel baseLabel = new JLabel("Base:");
        baseLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        innerPanel.add(baseLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        JTextField baseField = new JTextField();
        baseField.setFont(fuenteGrande);
        gbc.gridx = 1;
        innerPanel.add(baseField, gbc);

        gbc.anchor = GridBagConstraints.EAST;
        JLabel estadoLabel = new JLabel("Estado:");
        estadoLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        innerPanel.add(estadoLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        String[] estados = {"Pendiente", "Finalizado"};
        JComboBox<String> estadoBox = new JComboBox<>(estados);
        estadoBox.setFont(fuenteGrande);
        gbc.gridx = 1;
        innerPanel.add(estadoBox, gbc);

        gbc.anchor = GridBagConstraints.EAST;
        JLabel remotoLabel = new JLabel("Remoto:");
        remotoLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        innerPanel.add(remotoLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        JCheckBox remotoCheck = new JCheckBox("Sí");
        remotoCheck.setFont(fuenteGrande);
        remotoCheck.setBackground(Color.WHITE);
        gbc.gridx = 1;
        innerPanel.add(remotoCheck, gbc);

        // Descripción con JTextArea y JScrollPane
        gbc.anchor = GridBagConstraints.EAST;
        JLabel descripcionLabel = new JLabel("Descripción:");
        descripcionLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        innerPanel.add(descripcionLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        JTextArea descripcionField = new JTextArea(4, 20);
        descripcionField.setFont(fuenteGrande);
        descripcionField.setLineWrap(true);
        descripcionField.setWrapStyleWord(true);
        JScrollPane descripcionScroll = new JScrollPane(descripcionField);
        descripcionScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        descripcionScroll.setPreferredSize(new Dimension(300, 90));
        gbc.gridx = 1;
        innerPanel.add(descripcionScroll, gbc);

        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weighty = 1;

        JButton guardarButton = new JButton("Guardar");
        guardarButton.setFont(fuenteGrande);
        guardarButton.setBackground(new Color(186, 133, 255)); // Violeta claro
        guardarButton.setForeground(Color.WHITE);
        guardarButton.setFocusPainted(false);
        guardarButton.setPreferredSize(new Dimension(150, 45));
        innerPanel.add(guardarButton, gbc);

        guardarButton.addActionListener((ActionEvent e) -> {
            String fecha = fechaField.getText();
            String area = areaField.getText();
            String base = baseField.getText();
            String estado = (String) estadoBox.getSelectedItem();
            boolean remoto = remotoCheck.isSelected();
            String descripcion = descripcionField.getText();

            try {
                LocalDate fechaParsed = LocalDate.parse(fecha);
                Tarea tarea = new Tarea(fechaParsed, area, base, estado, remoto, descripcion);
                ExcelExporter.guardarTarea(tarea);
                JOptionPane.showMessageDialog(frame, "Tarea guardada con éxito.");
                fechaField.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                areaField.setText("");
                baseField.setText("");
                estadoBox.setSelectedIndex(0);
                remotoCheck.setSelected(false);
                descripcionField.setText("");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error al guardar la tarea: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Añadimos el panel blanco centrado al panel externo gris
        GridBagConstraints outerGbc = new GridBagConstraints();
        outerGbc.gridx = 0;
        outerGbc.gridy = 0;
        outerGbc.weightx = 1;
        outerGbc.weighty = 1;
        outerGbc.fill = GridBagConstraints.NONE;
        outerGbc.anchor = GridBagConstraints.CENTER;
        outerPanel.add(innerPanel, outerGbc);

        // Scroll si la ventana es muy chica
        JScrollPane scrollPane = new JScrollPane(outerPanel);
        scrollPane.setBorder(null);
        frame.setContentPane(scrollPane);

        frame.setVisible(true);
    }
}

/*package gui;

import com.formdev.flatlaf.FlatLightLaf;
import model.Tarea;
import excel.ExcelExporter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MainForm {
    public static void run() {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        JFrame frame = new JFrame("Registro de Tareas");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setMinimumSize(new Dimension(600, 400));
        frame.setLocationRelativeTo(null);

        // Panel externo con fondo gris
        JPanel outerPanel = new JPanel(new GridBagLayout());
        outerPanel.setBackground(new Color(230, 230, 230));

        // Panel interno blanco con bordes redondeados
        JPanel innerPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2.dispose();
            }
        };
        innerPanel.setOpaque(false);
        innerPanel.setBackground(Color.WHITE);
        innerPanel.setBorder(new EmptyBorder(30, 40, 30, 40)); // padding

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        Font fuenteGrande = new Font("SansSerif", Font.PLAIN, 20);

        // Helper: etiqueta derecha
        gbc.anchor = GridBagConstraints.EAST;

        JLabel fechaLabel = new JLabel("Fecha:");
        fechaLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy = 0;
        innerPanel.add(fechaLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        JTextField fechaField = new JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        fechaField.setFont(fuenteGrande);
        gbc.gridx = 1;
        innerPanel.add(fechaField, gbc);

        gbc.anchor = GridBagConstraints.EAST;
        JLabel areaLabel = new JLabel("Área:");
        areaLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        innerPanel.add(areaLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        JTextField areaField = new JTextField();
        areaField.setFont(fuenteGrande);
        gbc.gridx = 1;
        innerPanel.add(areaField, gbc);

        gbc.anchor = GridBagConstraints.EAST;
        JLabel baseLabel = new JLabel("Base:");
        baseLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        innerPanel.add(baseLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        JTextField baseField = new JTextField();
        baseField.setFont(fuenteGrande);
        gbc.gridx = 1;
        innerPanel.add(baseField, gbc);

        gbc.anchor = GridBagConstraints.EAST;
        JLabel estadoLabel = new JLabel("Estado:");
        estadoLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        innerPanel.add(estadoLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        String[] estados = {"Pendiente", "Finalizado"};
        JComboBox<String> estadoBox = new JComboBox<>(estados);
        estadoBox.setFont(fuenteGrande);
        gbc.gridx = 1;
        innerPanel.add(estadoBox, gbc);

        gbc.anchor = GridBagConstraints.EAST;
        JLabel remotoLabel = new JLabel("Remoto:");
        remotoLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        innerPanel.add(remotoLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        JCheckBox remotoCheck = new JCheckBox("Sí");
        remotoCheck.setFont(fuenteGrande);
        remotoCheck.setBackground(Color.WHITE);
        gbc.gridx = 1;
        innerPanel.add(remotoCheck, gbc);

        gbc.anchor = GridBagConstraints.EAST;
        JLabel descripcionLabel = new JLabel("Descripción:");
        descripcionLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        innerPanel.add(descripcionLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        JTextArea descripcionField = new JTextArea(4, 20);  // 4 filas, 20 columnas aprox.
descripcionField.setFont(fuenteGrande);
descripcionField.setLineWrap(true);
descripcionField.setWrapStyleWord(true);
JScrollPane descripcionScroll = new JScrollPane(descripcionField);

        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weighty = 1;

        JButton guardarButton = new JButton("Guardar");
        guardarButton.setFont(fuenteGrande);
        guardarButton.setBackground(new Color(186, 133, 255)); // Violeta claro
        guardarButton.setForeground(Color.WHITE);
        guardarButton.setFocusPainted(false);
        guardarButton.setPreferredSize(new Dimension(150, 45));
        innerPanel.add(guardarButton, gbc);

        guardarButton.addActionListener((ActionEvent e) -> {
            String fecha = fechaField.getText();
            String area = areaField.getText();
            String base = baseField.getText();
            String estado = (String) estadoBox.getSelectedItem();
            boolean remoto = remotoCheck.isSelected();
            String descripcion = descripcionField.getText();

            try {
                LocalDate fechaParsed = LocalDate.parse(fecha);
                Tarea tarea = new Tarea(fechaParsed, area, base, estado, remoto, descripcion);
                ExcelExporter.guardarTarea(tarea);
                JOptionPane.showMessageDialog(frame, "Tarea guardada con éxito.");
                fechaField.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                areaField.setText("");
                baseField.setText("");
                estadoBox.setSelectedIndex(0);
                remotoCheck.setSelected(false);
                descripcionField.setText("");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error al guardar la tarea: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Añadimos el panel blanco centrado al panel externo gris
        GridBagConstraints outerGbc = new GridBagConstraints();
        outerGbc.gridx = 0;
        outerGbc.gridy = 0;
        outerGbc.weightx = 1;
        outerGbc.weighty = 1;
        outerGbc.fill = GridBagConstraints.NONE;
        outerGbc.anchor = GridBagConstraints.CENTER;
        outerPanel.add(innerPanel, outerGbc);

        // Scroll si la ventana es muy chica
        JScrollPane scrollPane = new JScrollPane(outerPanel);
        scrollPane.setBorder(null);
        frame.setContentPane(scrollPane);

        frame.setVisible(true);
    }
}

/*package gui;

import com.formdev.flatlaf.FlatLightLaf;
import model.Tarea;
import excel.ExcelExporter;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MainForm {
    public static void run() {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        JFrame frame = new JFrame("Registro de Tareas");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setMinimumSize(new Dimension(600, 400));
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(230, 230, 230)); // Fondo gris claro
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.weighty = 0;

        Font fuenteGrande = new Font("SansSerif", Font.PLAIN, 22);

        JLabel fechaLabel = new JLabel("Fecha:");
        fechaLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(fechaLabel, gbc);

        JTextField fechaField = new JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        fechaField.setFont(fuenteGrande);
        gbc.gridx = 1;
        panel.add(fechaField, gbc);

        JLabel areaLabel = new JLabel("Área:");
        areaLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(areaLabel, gbc);

        JTextField areaField = new JTextField();
        areaField.setFont(fuenteGrande);
        gbc.gridx = 1;
        panel.add(areaField, gbc);

        JLabel baseLabel = new JLabel("Base:");
        baseLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(baseLabel, gbc);

        JTextField baseField = new JTextField();
        baseField.setFont(fuenteGrande);
        gbc.gridx = 1;
        panel.add(baseField, gbc);

        JLabel estadoLabel = new JLabel("Estado:");
        estadoLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(estadoLabel, gbc);

        String[] estados = {"Pendiente", "Finalizado"};
        JComboBox<String> estadoBox = new JComboBox<>(estados);
        estadoBox.setFont(fuenteGrande);
        gbc.gridx = 1;
        panel.add(estadoBox, gbc);

        JLabel remotoLabel = new JLabel("Remoto:");
        remotoLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(remotoLabel, gbc);

        JCheckBox remotoCheck = new JCheckBox("Sí");
        remotoCheck.setFont(fuenteGrande);
        remotoCheck.setBackground(new Color(200, 225, 255));
        gbc.gridx = 1;
        panel.add(remotoCheck, gbc);

        JLabel descripcionLabel = new JLabel("Descripción:");
        descripcionLabel.setFont(fuenteGrande);
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(descripcionLabel, gbc);

        JTextField descripcionField = new JTextField();
        descripcionField.setFont(fuenteGrande);
        gbc.gridx = 1;
        panel.add(descripcionField, gbc);

        JButton guardarButton = new JButton("Guardar");
        guardarButton.setFont(fuenteGrande);
        guardarButton.setBackground(new Color(186, 133, 255));
        guardarButton.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.weighty = 1;
        gbc.anchor = GridBagConstraints.NORTH;
        panel.add(guardarButton, gbc);

        guardarButton.addActionListener((ActionEvent e) -> {
            String fecha = fechaField.getText();
            String area = areaField.getText();
            String base = baseField.getText();
            String estado = (String) estadoBox.getSelectedItem();
            boolean remoto = remotoCheck.isSelected();
            String descripcion = descripcionField.getText();

            try {
                LocalDate fechaParsed = LocalDate.parse(fecha);
                Tarea tarea = new Tarea(fechaParsed, area, base, estado, remoto, descripcion);
                ExcelExporter.guardarTarea(tarea);
                JOptionPane.showMessageDialog(frame, "Tarea guardada con éxito.");
                fechaField.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                areaField.setText("");
                baseField.setText("");
                estadoBox.setSelectedIndex(0);
                remotoCheck.setSelected(false);
                descripcionField.setText("");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error al guardar la tarea: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.setContentPane(new JScrollPane(panel));
        frame.setVisible(true);
    }
}*/