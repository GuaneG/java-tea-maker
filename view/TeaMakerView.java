package view;

import model.TeaMakerModel;
import model.observer.ModelObserver;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class TeaMakerView extends JFrame implements ModelObserver {

    private JTextField txtFilled = new JTextField(5);
    private JLabel lblMonthlyTotal = new JLabel("10");

    private JButton btnFilled = new JButton("FILLED");
    private JButton btnStart = new JButton("START");
    private JButton btnBoil = new JButton("BOIL WATER");
    private JButton btnReset = new JButton("RESET");
    private JButton btnTotal = new JButton("Total Cups");

    private JPanel idleLed = led();
    private JPanel teaLed = led();
    private JPanel boilLed = led();
    private JPanel doneLed = led();

    private JTextArea txtMessages = new JTextArea(5, 25);

    private JLabel lblDay = new JLabel("-");
    private JLabel lblDate = new JLabel("-");

    // callbacks
    private Runnable onFilled, onStart, onBoil, onReset, onTotal;

    public TeaMakerView() {
        setTitle("Tea Maker");
        setSize(650, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));
        add(topPanel(), BorderLayout.NORTH);
        add(centerPanel(), BorderLayout.CENTER);
        add(bottomPanel(), BorderLayout.SOUTH);
    }

    /* -------------------- PANELS -------------------- */

    private JPanel topPanel() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        p.add(new JLabel("Filled:"));
        p.add(txtFilled);
        p.add(btnFilled);
        p.add(btnStart);
        p.add(btnBoil);

        p.add(Box.createHorizontalStrut(20));
        p.add(btnTotal);
        p.add(new JLabel("Monthly Total Cups:"));
        p.add(lblMonthlyTotal);

        btnFilled.addActionListener(e -> onFilled.run());
        btnStart.addActionListener(e -> onStart.run());
        btnBoil.addActionListener(e -> onBoil.run());
        btnTotal.addActionListener(e -> onTotal.run());

        return p;
    }

    private JPanel centerPanel() {
        JPanel p = new JPanel(new GridLayout(1, 2, 15, 10));
        p.add(statePanel());
        p.add(messagePanel());
        return p;
    }

    private JPanel bottomPanel() {
        JPanel p = new JPanel(new BorderLayout());

        JPanel dd = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dd.add(new JLabel("Day:"));
        dd.add(lblDay);
        dd.add(Box.createHorizontalStrut(20));
        dd.add(new JLabel("Date:"));
        dd.add(lblDate);

        JPanel resetPanel = new JPanel();
        btnReset.setFont(new Font("Arial", Font.BOLD, 14));
        btnReset.addActionListener(e -> onReset.run());
        resetPanel.add(btnReset);

        p.add(dd, BorderLayout.WEST);
        p.add(resetPanel, BorderLayout.EAST);

        return p;
    }

    /* -------------------- SUB PANELS -------------------- */

    private JPanel statePanel() {
        JPanel p = new JPanel(new GridLayout(4, 2, 10, 10));
        p.setBorder(new TitledBorder("State LEDs"));

        p.add(new JLabel("IDLE"));
        p.add(idleLed);
        p.add(new JLabel("MAKING TEA"));
        p.add(teaLed);
        p.add(new JLabel("BOILING WATER"));
        p.add(boilLed);
        p.add(new JLabel("DONE"));
        p.add(doneLed);

        return p;
    }

    private JPanel messagePanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(new TitledBorder("Messages / Warnings"));

        txtMessages.setEditable(false);
        txtMessages.setLineWrap(true);
        txtMessages.setWrapStyleWord(true);

        p.add(new JScrollPane(txtMessages), BorderLayout.CENTER);
        return p;
    }

    private JPanel led() {
        JPanel p = new JPanel();
        p.setPreferredSize(new Dimension(40, 20));
        p.setBackground(Color.LIGHT_GRAY);
        p.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        return p;
    }

    /* -------------------- OBSERVER -------------------- */

    @Override
    public void onModelChanged(TeaMakerModel model) {

        resetLeds();
        resetLeds();

        switch (model.getStateName()) {
            case "IDLE":
                idleLed.setBackground(Color.YELLOW);
                break;
            case "MAKING TEA":
                teaLed.setBackground(Color.YELLOW);
                break;
            case "BOILING WATER":
                boilLed.setBackground(Color.YELLOW);
                break;
            case "DONE":
                doneLed.setBackground(Color.GREEN);
                break;
        }


        txtMessages.setText(model.getMessage());
        lblMonthlyTotal.setText(String.valueOf(model.getMonthlyTotal()));

        lblDay.setText(model.getDay());
        lblDate.setText(model.getDate());
    }

    private void resetLeds() {
        idleLed.setBackground(Color.LIGHT_GRAY);
        teaLed.setBackground(Color.LIGHT_GRAY);
        boilLed.setBackground(Color.LIGHT_GRAY);
        doneLed.setBackground(Color.LIGHT_GRAY);
    }

    /* -------------------- CALLBACKS -------------------- */

    public void onFilled(Runnable r) { onFilled = r; }
    public void onStart(Runnable r) { onStart = r; }
    public void onBoil(Runnable r) { onBoil = r; }
    public void onReset(Runnable r) { onReset = r; }
    public void onTotal(Runnable r) { onTotal = r; }

    public String getFilledText() {
        return txtFilled.getText();
    }

    public void clearFilled() {
        txtFilled.setText("");
    }
}
