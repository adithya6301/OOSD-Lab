class Room<T,U>{
	T para1;
	U para2;
	
	Room(T para1, U para2){
		this.para1 = para1;
		this.para2 = para2;
	}
	
	public T getPara1() {
		return para1;
	}
	
	public U getPara2() {
		return para2;
	}
}

public class prg1 {
	public static void main(String[] args) {
		Room R1 = new Room(101,"Room id 1");
		Room R2 = new Room("Room id 2",35000);
		
		System.out.println("Room Details");
		System.out.println("Room1:\nRoom No: "+R1.getPara1()+"\nRoom ID: "+R1.getPara2());
	}
}
