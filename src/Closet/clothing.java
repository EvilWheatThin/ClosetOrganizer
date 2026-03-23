package Closet;
public class clothing {
	String color;
	String size;
	boolean top;
	boolean bottom;
	String name;
	String description;
	int itemNumber;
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
	
	public void setItemNumber(int i) {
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
	
	public int getItemNumber() {
		return itemNumber;
	}
	
	public String getType() {
		return type;
	}
	
	public clothing(String color, String size,String type) {
		this.color=color;
		this.size=size;
		//n=name;
		//d=description;
		//t=top;
		//b=bottom;
		//i=itemNumber;
		this.type=type;
	}
	
	@Override
	public String toString() {
		return type + " "+size + " "+ color;
	}
}
