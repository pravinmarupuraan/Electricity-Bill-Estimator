package billjava;

import java.awt.*;
import java.awt.event.*;

public class ElectricityBillEstimator extends Frame implements ActionListener {

    Label nameLabel, meterLabel, consumptionLabel, rateLabel, fixedLabel;
    TextField nameField, meterField, consumptionField, rateField, fixedField;
    Button calcButton, clearButton, exitButton;
    TextArea resultArea;

    ElectricityBillEstimator() {
        setTitle("Electricity Consumption Monitoring and Bill Estimator");
        setSize(600, 500);
        setLayout(null);
        setBackground(new Color(230, 245, 255));

        // Labels
        nameLabel = new Label("Customer Name:");
        meterLabel = new Label("Meter Number:");
        consumptionLabel = new Label("Monthly Consumption (kWh):");
        rateLabel = new Label("Rate per kWh:");
        fixedLabel = new Label("Fixed Monthly Charges:");

        // Text Fields
        nameField = new TextField();
        meterField = new TextField();
        consumptionField = new TextField();
        rateField = new TextField();
        fixedField = new TextField();

        // Buttons
        calcButton = new Button("Calculate");
        clearButton = new Button("Clear");
        exitButton = new Button("Exit");

        // Text Area for Result
        resultArea = new TextArea("", 6, 40, TextArea.SCROLLBARS_VERTICAL_ONLY);
        resultArea.setEditable(false);

        // Set positions
        nameLabel.setBounds(80, 70, 180, 25);
        meterLabel.setBounds(80, 110, 180, 25);
        consumptionLabel.setBounds(80, 150, 180, 25);
        rateLabel.setBounds(80, 190, 180, 25);
        fixedLabel.setBounds(80, 230, 180, 25);

        nameField.setBounds(280, 70, 200, 25);
        meterField.setBounds(280, 110, 200, 25);
        consumptionField.setBounds(280, 150, 200, 25);
        rateField.setBounds(280, 190, 200, 25);
        fixedField.setBounds(280, 230, 200, 25);

        calcButton.setBounds(80, 280, 100, 30);
        clearButton.setBounds(200, 280, 80, 30);
        exitButton.setBounds(300, 280, 80, 30);
        resultArea.setBounds(100, 400, 500, 200);

        // Add components
        add(nameLabel);
        add(meterLabel);
        add(consumptionLabel);
        add(rateLabel);
        add(fixedLabel);
        add(nameField);
        add(meterField);
        add(consumptionField);
        add(rateField);
        add(fixedField);
        add(calcButton);
        add(clearButton);
        add(exitButton);
        add(resultArea);

        // Event handling
        calcButton.addActionListener(this);
        clearButton.addActionListener(this);
        exitButton.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == calcButton) {
            try {
                String name = nameField.getText();
                String meterNo = meterField.getText();
                double consumption = Double.parseDouble(consumptionField.getText());
                double rate = Double.parseDouble(rateField.getText());
                double fixed = Double.parseDouble(fixedField.getText());

                double estimatedBill = (consumption * rate) + fixed;
                double dailyAverage = consumption / 30;

                String output = String.format(
                        "---- Electricity Bill Estimation ----\n" +
                        "Customer Name: %s\n" +
                        "Meter Number: %s\n" +
                        "Consumption: %.2f kWh\n" +
                        "Rate: %.2f per kWh\n" +
                        "Fixed Charges: %.2f\n" +
                        "-----------------------------------\n" +
                        "Estimated Monthly Bill: %.2f\n" +
                        "Average Daily Consumption: %.2f kWh\n",
                        name, meterNo, consumption, rate, fixed, estimatedBill, dailyAverage);

                resultArea.setText(output);
            } catch (NumberFormatException ex) {
                resultArea.setText("⚠ Please enter valid numeric values for consumption, rate, and fixed charges!");
            }
        } 
        else if (e.getSource() == clearButton) {
            nameField.setText("");
            meterField.setText("");
            consumptionField.setText("");
            rateField.setText("");
            fixedField.setText("");
            resultArea.setText("");
        } 
        else if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new ElectricityBillEstimator();
    }
}
