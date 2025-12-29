
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class Task6{
    public static void main(String[] args) {
        String InputFile = "input.csv";
        String OutputFile = "output_new_york.csv";
        try(BufferedReader bufr = new BufferedReader(new FileReader(InputFile));
        BufferedWriter bufw = new BufferedWriter(new FileWriter(OutputFile))){
            String line;
            boolean isHead = true;
            if((line = bufr.readLine()) != null){
                bufw.write(line);
                bufw.newLine();
            }
            while((line = bufr.readLine())!=null){
                String [] col = line.split(",");
                if(col.length==3){
                    String name = col[0];
                    String age = col[1];
                    String city = col[2];
                    if("New York".equalsIgnoreCase(city)){
                        bufw.write(line);
                        bufw.newLine();
                    } 
                }
            }
        }catch(IOException e){
            e.printStackTrace();
        }

    }
}