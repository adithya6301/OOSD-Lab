import java.io.Serializable;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

class Room implements Serializable{
	int roomNo;
    String roomType;
    double price;
    boolean isBooked;
    String guestName;

    Room(int roomNo, String roomType, double price, boolean isBooked, String guestName) {
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.price = price;
        this.isBooked = isBooked;
        this.guestName = guestName;
    }
}


public class prg2 {
	public static void main(String[] args) {
		
		try {
			FileOutputStream fos = new FileOutputStream("rooms.dat");
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			
			Room r1 = new Room(101, "Deluxe", 3000, true, "Adithya");
			Room r2 = new Room(102, "Standard", 2000, false, "None");
			
			oos.writeObject(r1);
			oos.writeObject(r2);
			
			oos.close();
			fos.close();
		}catch(IOException e ) {
			System.out.println("Error : "+e.getMessage());
		}
		
		try {
			FileInputStream fis = new FileInputStream("rooms.dat");
			ObjectInputStream ois = new ObjectInputStream(fis);
			
			Room r3 = (Room) ois.readObject();
			Room r4 = (Room) ois.readObject();
			
			System.out.println("Room No: " + r3.roomNo);
            System.out.println("Type: " + r3.roomType);
            System.out.println("Price: " + r3.price);
            System.out.println("Booked: " + r3.isBooked);
            System.out.println("Guest: " + r3.guestName);

            System.out.println("\nRoom No: " + r4.roomNo);
            System.out.println("Type: " + r4.roomType);
            System.out.println("Price: " + r4.price);
            System.out.println("Booked: " + r4.isBooked);
            System.out.println("Guest: " + r4.guestName);
            
            ois.close();
            fis.close();
		}catch(IOException | ClassNotFoundException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

}
