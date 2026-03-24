package Closet;
public class clothing {
	String color;
	String size;
	boolean top;
	boolean bottom;
	String name;
	String description;
	String itemNumber;
	String type;
	
	
	public void setColor(String c) {
		c=color;
	}
	
	public void setSize(String s) {
		s=size;
	}
	
	public void setTop(boolean t) {
		t=top;
	}
	
	public void setBottom(boolean b) {
		b=bottom;
		
	}
	
	public void setName(String n) {
		n=name;
	}
	
	public void setDescription(String d) {
		d=description;
	}
	
	public void setItemNumber(String i) {
		i = itemNumber;
	}
	
	public void setType(String ty) {
		ty=type;
	}
	public String getColor() {
		return color;
	}
	
	public String getSize() {
		return size;
	}
	
	public boolean getTop() {
		return top;
	}
	
	public boolean getBottom() {
		return bottom;
	}
	
	public String getName() {
		return name;
		}
	
	public String getDescription() {
		return description;
	}
	
	public String getItemNumber() {
		return itemNumber;
	}
	
	public String getType() {
		return type;
	}
	
	public clothing(String name, String color, String size,String type, String itemNumber, String description) {
		this.color=color;
		this.size=size;
		this.name=name;
		this.description=description;
		//t=top;
		//b=bottom;
		this.itemNumber=itemNumber;
		this.type=type;
	}
	
	@Override
	public String toString() {
		return name +" " +type+ " "+size + " "+ color+" "+itemNumber+" "+ description;
	}
}
