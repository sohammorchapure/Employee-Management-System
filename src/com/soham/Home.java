package com.soham;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Home extends JFrame implements ActionListener {

    JButton add, view, update, remove;

    Home(){

       setLayout(null);

       ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
       Image i2 = i1.getImage().getScaledInstance(1120, 630, Image.SCALE_DEFAULT);
       ImageIcon i3 = new ImageIcon(i2);
       JLabel image = new JLabel(i3);
       image.setBounds(0, 0, 1120, 630);
       add(image);

       JLabel heading = new JLabel("Employee Management System");
       heading.setBounds(620, 10, 450, 40);
       heading.setFont(new Font("Railway", Font.BOLD, 25));
       image.add(heading);

       add = new JButton("Add Employee");
       add.setBounds(600, 70, 200, 40);
       add.addActionListener(this);
       image.add(add);

       view = new JButton("View Employees");
       view.setBounds(820, 70, 200, 40);
       view.addActionListener(this);
       image.add(view);

       update = new JButton("Update Employee");
       update.setBounds(600, 130, 200, 40);
       update.addActionListener(this);
       image.add(update);

       remove = new JButton("Remove Employee");
       remove.setBounds(820, 130, 200, 40);
       remove.addActionListener(this);
       image.add(remove);

       setSize(1120, 630);
       setLocation(130, 50);
       setVisible(true);
    }


    public static void main(String[] args){

        new Home();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
          if (e.getSource() == add){
              setVisible(false);
              new AddEmployee();
          } else if (e.getSource() == view) {
              setVisible(false);
              new ViewEmployees();
          } else if (e.getSource() == update){
              setVisible(false);
              new ViewEmployees();
          } else {
              setVisible(false);
              new RemoveEmployee();
          }
    }
}
