package org.maax123123;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UI {
    JFrame frame;
    JLabel title;
    JRadioButton[] unitButtons;
    ButtonGroup group;
    JPanel radioPanel;
    JPanel panel;
    JTextField input;
    JButton convertButton;
    JLabel result;

    public UI() {
        createComponents();
        layout();
        setupWindow();
        addHint(input, "Введите число");
    }

    private void createComponents() {
        frame = new JFrame();
        title = new JLabel();
        unitButtons = new JRadioButton[]{
                new JRadioButton("Килобайт", true),
                new JRadioButton("Мегабайт"),
                new JRadioButton("Гигабайт"),
                new JRadioButton("Терабайт"),
                new JRadioButton("Петабайт"),
                new JRadioButton("Эксабайт"),
                new JRadioButton("Зеттабайт"),
                new JRadioButton("Йоттабайт")
        };
        group = new ButtonGroup();
        radioPanel = new JPanel();
        radioPanel.setLayout(new GridLayout(0, 1, 0, 3));
        input = new JTextField();
        convertButton = new JButton();
        result = new JLabel("Ответ");
        for (int i = 0; i < 8; i++) {
            System.out.println("[RadioButton]added: " + unitButtons[i].getText());
            group.add(unitButtons[i]);
            radioPanel.add(unitButtons[i]);
        }
        show();
    }

    private void show(){
        frame.setVisible(true);
        frame.pack();
    }

    private void layout() {
        JPanel bottom = new JPanel(new GridLayout(0, 1, 0, 5));
        bottom.add(input);
        bottom.add(convertButton);
        bottom.add(result);

        panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(title, BorderLayout.NORTH);
        panel.add(radioPanel, BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        frame.setLayout(new BorderLayout(10, 10));
        frame.add(panel, BorderLayout.CENTER);
    }

    private void setupWindow() {
        frame.setSize(400, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        input.setOpaque(true);
        panel.setBackground(Color.DARK_GRAY);
        input.setBackground(Color.DARK_GRAY);
        input.setForeground(Color.WHITE);
        result.setBackground(Color.DARK_GRAY);
        convertButton.setBackground(Color.RED);
        convertButton.setText("Посчитать");
        for (int i = 0; i <8; i++) {
            unitButtons[i].setBackground(Color.DARK_GRAY);
            unitButtons[i].setForeground(Color.WHITE);
        }
        convertButton.addActionListener(e -> {
            if (input.getForeground().equals(Color.GRAY)) {
                JOptionPane.showMessageDialog(frame,
                        "Введите число", "Ошибка", JOptionPane.ERROR_MESSAGE);
                return;
            }

            long val;
            try {
                val = Long.parseLong(input.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Введите целое число", "Ошибка", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int index = 0;
            for (int i = 0; i < 8; i++) {
                if (unitButtons[i].isSelected()) {
                    index = i;
                }
            }

            result.setText(Converter.convert(index + 2, val) + " байт");
        });

    }

    private void addHint(JTextField field, String hint) {
        field.setText(hint);
        field.setForeground(Color.GRAY);

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(hint)) {
                    field.setText("");
                    field.setForeground(Color.WHITE);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(hint);
                    field.setForeground(Color.GRAY);
                }
            }
        });
    }

    public JFrame getFrame() {
        return frame;
    }

    public void setFrame(JFrame frame) {
        this.frame = frame;
    }

    public JLabel getTitle() {
        return title;
    }

    public void setTitle(JLabel title) {
        this.title = title;
    }

    public JRadioButton[] getUnitButtons() {
        return unitButtons;
    }

    public void setUnitButtons(JRadioButton[] unitButtons) {
        this.unitButtons = unitButtons;
    }

    public ButtonGroup getGroup() {
        return group;
    }

    public void setGroup(ButtonGroup group) {
        this.group = group;
    }

    public JPanel getRadioPanel() {
        return radioPanel;
    }

    public void setRadioPanel(JPanel radioPanel) {
        this.radioPanel = radioPanel;
    }

    public JPanel getPanel() {
        return panel;
    }

    public void setPanel(JPanel panel) {
        this.panel = panel;
    }

    public JTextField getInput() {
        return input;
    }

    public void setInput(JTextField input) {
        this.input = input;
    }

    public JButton getConvertButton() {
        return convertButton;
    }

    public void setConvertButton(JButton convertButton) {
        this.convertButton = convertButton;
    }

    public JLabel getResult() {
        return result;
    }

    public void setResult(JLabel result) {
        this.result = result;
    }
}
