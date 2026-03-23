package Closet;
import javax.swing.*;



import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;


public class closetOrganizerGUI {

	private JFrame frame;
	private JComboBox<String> colorBox;
	private JComboBox<String> sizeBox;
	private JComboBox<String> topBox;
	
	private ArrayList<clothing> clothes;
	private DefaultListModel<clothing> list;
	private JList<clothing>clothesList;
	
	
	public closetOrganizerGUI() {
		initialize(); 
	}
		
	public void initialize() {
	frame = new JFrame();
	this.frame.setTitle("Closet Organizer");
	this.frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	this.frame.setSize(1000,1000);
	this.frame.setLayout(new GridLayout(5,2));
	this.frame.setLocationRelativeTo(null);
	this.frame.setResizable(false);
	
	
	
	colorBox = new JComboBox<>(new String[] {"red","green","blue","purple","pink","orange","black","brown","white","grey"});
	sizeBox = new JComboBox<>(new String[] {"S","M","L","XL","XXL","3XL"});
	topBox = new JComboBox<>(new String[] {"Top","Bottom"});
	
	JButton addButton= new JButton("add");
	
	list=new DefaultListModel<>();
	clothes=new ArrayList<>();
	clothesList=new JList<>(list);
	
	addButton.addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			String color = (String)colorBox.getSelectedItem();
			String size = (String)sizeBox.getSelectedItem();
			String type = (String)topBox.getSelectedItem();
			
			clothing item=new clothing(color, size, type);
			
			clothes.add(item);
			list.addElement(item);
			
		}
	});
	this.frame.add(new JLabel("type:"));
	this.frame.add(topBox);
	this.frame.add(new JLabel("size:"));
	this.frame.add(sizeBox);
	this.frame.add(new JLabel("color"));
	this.frame.add(colorBox);
	this.frame.add(addButton);
	this.frame.add(new JScrollPane(clothesList));
	this.frame.setVisible(true);
	}
	
	}
