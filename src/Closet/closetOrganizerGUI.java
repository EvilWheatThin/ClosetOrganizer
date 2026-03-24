package Closet;
import javax.swing.*;



import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class closetOrganizerGUI {

	private JFrame frame;
	private JComboBox<String> colorBox;
	private JComboBox<String> sizeBox;
	private JComboBox<String> typeBox;
	private JComboBox<String> subTypeBox;
	Map<String, String[]> subTypeMap;
	
	private ArrayList<clothing> clothes;
	private DefaultListModel<clothing> list;
	private JList<clothing>clothesList;
	private JTextField nameField;
	private JTextField descriptionField;
	private JTextField itemNumberField;
	
	
	public closetOrganizerGUI() {
		initialize(); 
	}
		
	public void initialize() {
	frame = new JFrame();
	this.frame.setTitle("Closet Organizer");
	this.frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	this.frame.setSize(1440,2560);
	this.frame.setLayout(new GridLayout(5,2));
	this.frame.setLocationRelativeTo(null);
	this.frame.setResizable(false);
	
	
	
	colorBox = new JComboBox<>(new String[] {"red","green","blue","purple","pink","orange","black","brown","white","grey"});
	sizeBox = new JComboBox<>(new String[] {"S","M","L","XL","XXL","3XL"});
	typeBox = new JComboBox<>(new String[] {"Top","Bottom"});
	subTypeBox= new JComboBox<>();
	subTypeMap=new HashMap<>();
	nameField = new JTextField();
	descriptionField= new JTextField();
	itemNumberField= new JTextField();
	
	subTypeMap.put("Top", new String[] {"T-Shirt","Long Sleeve","Tank Top"});
	subTypeMap.put("Bottom", new String[] {"Pants","Shorts","Skirts"});
	JButton addButton= new JButton("add");
	
	list=new DefaultListModel<>();
	clothes=new ArrayList<>();
	clothesList=new JList<>(list);
	
	typeBox.addActionListener(e -> {
		String selectString = (String) typeBox.getSelectedItem();
		
		subTypeBox.removeAllItems();
		
		String[] subtype= subTypeMap.get(selectString);
		
		if(subtype != null) {
			for(String item : subtype) {
				subTypeBox.addItem(item);
			}
		}
	});
	
	addButton.addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			String color = (String)colorBox.getSelectedItem();
			String size = (String)sizeBox.getSelectedItem();
			String type = (String)typeBox.getSelectedItem();
			String subType=(String)subTypeBox.getSelectedItem();
			String name = (String)nameField.getText();
			if(nameField.getText().trim().isEmpty()) {
				JOptionPane.showMessageDialog( nameField, "please enter a name");
				return;
			}
			String description = (String)descriptionField.getText();
			if(descriptionField.getText().trim().isEmpty()) {
				JOptionPane.showMessageDialog( descriptionField, "please enter a description");
				return;
			}
			String itemNumber = (String)itemNumberField.getText();
			
			if(itemNumberField.getText().trim().isEmpty()) {
				JOptionPane.showMessageDialog( itemNumberField, "please enter a number");
				return;
			}
			type=subType;
			clothing item=new clothing(name, color, size, type, itemNumber, description);
			
			clothes.add(item);
			list.addElement(item);
			
		}
	});
	
	this.frame.add(new JLabel("name:"));
	this.frame.add(nameField);
	this.frame.add(new JLabel("type:"));
	this.frame.add(typeBox);
	this.frame.add(new JLabel("subtype:"));
	this.frame.add(subTypeBox);
	this.frame.add(new JLabel("size:"));
	this.frame.add(sizeBox);
	this.frame.add(new JLabel("color"));
	this.frame.add(colorBox);
	this.frame.add(new JLabel("item number:"));
	this.frame.add(itemNumberField);
	this.frame.add(new JLabel("description:"));
	this.frame.add(descriptionField);
	this.frame.add(addButton);
	this.frame.add(new JScrollPane(clothesList));
	this.frame.setVisible(true);
	}
	
	}
