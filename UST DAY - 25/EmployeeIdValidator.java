import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EmployeeIdValidator{
	public static void main(String args[]) {
		List<String[]> list = new ArrayList<>();
		String file = "Data.csv";
		try(BufferedReader in = new BufferedReader(new FileReader(file))){
			String line;
			while((line = in.readLine())!=null) {
				String [] str = line.split(",");
				list.add(str);
			}
            list.remove(0);
            System.out.println(list.size());
			for(String[] s: list) {
			System.out.println(Arrays.asList(s));
			}
        
		}catch(IOException e) {
			e.printStackTrace();
        }
	}
}

