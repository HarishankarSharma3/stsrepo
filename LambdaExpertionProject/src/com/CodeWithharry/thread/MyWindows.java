package com.CodeWithharry.thread;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class MyWindows {
	public static void main(String[] args) {
		JFrame jframe= new JFrame("My Windows");
		jframe.setSize(400, 400);
		jframe.setLayout(new FlowLayout() );
		// create button and add jframe 
		JButton jButton= new JButton("Click");
		
		jButton.addActionListener((ActionEvent e)->{
			System.out.println("Button click"); 
			JOptionPane.showMessageDialog(null,"Hyy ,Button click");
			
		} );
		
		
		jButton.addMouseMotionListener(new MouseMotionListener() {
			
			@Override
			public void mouseMoved(MouseEvent e) {
				System.out.println("hyy,mouses");
			}
			
			@Override
			public void mouseDragged(MouseEvent e) {
				System.out.println("mouseDragged");
			}
		});
		
		/*
		 * jButton.addActionListener(new ActionListener() {
		 * 
		 * @Override public void actionPerformed(ActionEvent e) {
		 * System.out.println("Button click"); JOptionPane.showMessageDialog(null,
		 * "Hyy ,Button click");
		 * 
		 * } });
		 */
		jframe.add(jButton);
		jframe.setDefaultCloseOperation(jframe.EXIT_ON_CLOSE);
		jframe.setVisible(true);
		
	}

}
