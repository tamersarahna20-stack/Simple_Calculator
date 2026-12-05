import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calc implements ActionListener {
    JFrame frame;
    JTextField textField;
    JPanel panel;
    JButton[] numButtons = new  JButton[10];
    JButton[] clickButtons;
    JButton addButton , subButton , mulButton , divButton , equButton , decButton , clrButton , delButton , negButton ;
    Font font = new Font("MV Boli", Font.BOLD, 30);

    double num1=0,num2=0,result=0;
    char operator;
    Calc(){
        frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420,550);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        textField = new JTextField();
        textField.setBounds(50,25,300,50);
        textField.setFont(font);
        textField.setEditable(false);

        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        equButton = new JButton("=");
        decButton = new JButton(".");
        clrButton = new JButton("Clr");
        delButton = new JButton("Del");
        negButton = new JButton("(-)");
        clickButtons = new JButton[]{addButton, subButton, mulButton, divButton,decButton,equButton,delButton,clrButton,negButton};
        for(int i=0;i<clickButtons.length;i++){
            clickButtons[i].addActionListener(this);
            clickButtons[i].setFont(font);
            clickButtons[i].setFocusable(false);
        }
        for(int i=0;i<numButtons.length;i++){
            numButtons[i] = new JButton(String.valueOf(i));
            numButtons[i].addActionListener(this);
            numButtons[i].setFont(font);
            numButtons[i].setFocusable(false);
        }
        delButton.setBounds(50,430,100,50);
        clrButton.setBounds(150,430,100,50);
        negButton.setBounds(250,430,100,50);
        panel = new JPanel();
        panel.setBounds(50,100,300,300);
        panel.setLayout(new GridLayout(4,4,10,10));
       // panel.setBackground(Color.GRAY);
        panel.add(numButtons[1]); panel.add(numButtons[2]); panel.add(numButtons[3]); panel.add(addButton);
        panel.add(numButtons[4]); panel.add(numButtons[5]); panel.add(numButtons[6]); panel.add(subButton);
        panel.add(numButtons[7]); panel.add(numButtons[8]); panel.add(numButtons[9]); panel.add(mulButton);
        panel.add(decButton); panel.add(numButtons[0]); panel.add(equButton); panel.add(divButton);
        frame.add(textField);
        frame.add(delButton);
        frame.add(clrButton);
        frame.add(negButton);
        frame.add(panel);
        frame.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        for(int i = 0 ; i < numButtons.length ; i++){
            if(e.getSource() == numButtons[i]){
                textField.setText(textField.getText().concat(String.valueOf(i)));
               // num1 = Double.parseDouble(textField.getText());
            }
        }
        if(e.getSource() == decButton){
            if (!textField.getText().contains(".")){
                textField.setText(textField.getText().concat("."));
            }
        }
        if(e.getSource() == addButton){
            if(!textField.getText().isEmpty()){
                num1 = Double.parseDouble(textField.getText());
                operator = '+';
                textField.setText("");
            }
        }
        if(e.getSource() == subButton){
            if(!textField.getText().isEmpty()){
                num1 = Double.parseDouble(textField.getText());
                operator = '-';
                textField.setText("");
            }
        }
        if(e.getSource() == mulButton){
            if(!textField.getText().isEmpty()){
                num1 = Double.parseDouble(textField.getText());
                operator = '*';
                textField.setText("");
            }
        }
        if(e.getSource() == divButton){
            if(!textField.getText().isEmpty()){
                num1 = Double.parseDouble(textField.getText());
                operator = '/';
                textField.setText("");
            }
        }
        if(e.getSource() == delButton){
            String str = textField.getText();
            if(!str.isEmpty()){
                textField.setText(str.substring(0,str.length()-1));
            }
        }
        if(e.getSource() == clrButton){
            textField.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
        }
        if(e.getSource() == equButton){
            if(!textField.getText().isEmpty()){
                num2 = Double.parseDouble(textField.getText());
                switch (operator){
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/': if(num2==0){ textField.setText("Error!"); return;} result = num1 / num2; break;
                }
                textField.setText(String.valueOf(result));
                num1 = result;

            }
        }
        if(e.getSource() == negButton){
            if(!textField.getText().isEmpty()) {
                double temp = Double.parseDouble(textField.getText());
                temp *= -1;
                textField.setText(String.valueOf(temp));
            }
        }
    }
}