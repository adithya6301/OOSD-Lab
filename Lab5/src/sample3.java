import java.io.FileOutputStream;
import java.io.IOException;
public class sample3 {
	public static void main(String[] args) {
		FileOutputStream fos = null;
		
		try {
			fos = new FileOutputStream("D:/eclipse/Lab5/src/output.txt");
			
			String message = "Welcome to Java\nFolks!";
			byte[] data = message.getBytes();
			fos.write(data);
			System.out.println("Data written successfully!!");
		}catch(IOException e) {
			System.out.println("Could not write to File\nError: "+e.getMessage());
		}finally {
			try {
				if(fos!=null) {
					fos.close();
				}
			}catch(IOException e) {
				System.out.println("Error Closing FIle");
			}
		}
	}
}
