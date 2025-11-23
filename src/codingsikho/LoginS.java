package codingsikho;

import javax.swing.*;
import java.awt.event.*;

class LoginS extends JFrame {
	JLabel l1, l2, l3, l4;
	JTextField t1;
	JPasswordField t2;
	JButton b1, b2;

	LoginS(String s1) {
		super(s1);
	}

	LoginS() {

	}

	public void setComponents() {
		/*
		 * JLabel l1=new JLabel("Welcome"); JTextField t1=new JTextField();
		 * setLayout(null); l1.setBounds(200,200,100,30); t1.setBounds(200,200,100,30);
		 * add(l1); add(t1);
		 */

		l1 = new JLabel("Welcome to learnng");
		l2 = new JLabel("username");
		l3 = new JLabel("Password");
		l4 = new JLabel("lable4");
		t1 = new JTextField();
		t2 = new JPasswordField();
		b1 = new JButton("Login");
		b2 = new JButton("Clear");
		setLayout(null);
		add(l1);
		add(l2);
		add(l3);
		add(l4);
		add(t1);
		add(t2);
		add(b1);
		add(b2);
		l1.setBounds(100, 50, 300, 30);
		l2.setBounds(100, 200, 100, 30);
		l3.setBounds(100, 350, 100, 30);
		l4.setBounds(100, 550, 100, 30);
		t1.setBounds(350, 200, 100, 30);
		t2.setBounds(350, 350, 100, 30);
		b1.setBounds(200, 450, 100, 30);
		b2.setBounds(400, 450, 100, 30);
		b1.addActionListener(new Login());
		b1.addActionListener(new Clear());

	}

	public static void main(String[] args) {
		LoginS s1 = new LoginS("Do hard lebour for get success");
		/*
		 * JFrame j1 = new JFrame("Welcome to facebook");
		 * 
		 * j1.setSize(500,500); j1.setVisible(true);
		 * j1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		 */
		s1.setSize(600, 600);
		s1.setComponents();
		s1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		s1.setVisible(true);

	}

	class Login implements ActionListener {

		public void actionPerformed(ActionEvent e1) {
			String s1 = t1.getText().trim();
			String s2 = t2.getText().trim();
			if (s1.equalsIgnoreCase("coding") && s2.equalsIgnoreCase("seekho")) 
			{
				l4.setText("Login successful");
			} else {
				l4.setText("Login denied");
			}

		}

	}
	
	class Clear implements ActionListener {

		public void actionPerformed(ActionEvent e1) {
			t1.setText("");
			t2.setText("");
	}
}
}


