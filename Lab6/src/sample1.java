import java.io.RandomAccessFile;
import java.io.IOException;
public class sample1{
	public static void main(String[] args) {
	try {
		RandomAccessFile raf = new RandomAccessFile("data.txt","rw");
		
		raf.writeInt(101);
		raf.writeUTF("Java");
		raf.writeDouble(99.5);
		
		raf.seek(0);
		
		System.out.println("File Contents:\n");
		int id =raf.readInt();
		String name =raf.readUTF();
		Double marks =raf.readDouble();
		System.out.println("ID: " + id);
		System.out.println("Name: " + name);
		System.out.println("Marks: " + marks);
		
		raf.seek(4);
		System.out.println("Name (Random Access):"+raf.readUTF());
		raf.close();
	}catch(IOException e) {
		System.out.println("Error: "+e.getMessage());
	}
}
}
