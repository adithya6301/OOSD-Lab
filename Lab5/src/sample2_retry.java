import java.io.FileInputStream;
import java.io.IOException;
public class sample2_retry {
	public static void main(String[] args) {
		FileInputStream fis = null;
		
		try {
			fis = new FileInputStream("D:/eclipse/Lab5/src/input.txt");
			
			int data;
			while((data=fis.read())!= -1) {
				System.out.print((char) data);
			}
		}catch(IOException e) {
			System.out.println("Error: "+ e.getMessage());
		}finally {
			try {
				if(fis!=null) {
					fis.close();
				}
			}catch(IOException e) {
				System.out.println("Error Closing File");
			}
		}
	}
}
