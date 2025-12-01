import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        String output = "output.txt";
        PrintWriter outWriter = new PrintWriter(output);
        challenge1(outWriter);

        //close printwriter
        outWriter.close();
    }

    //function for challenge 1
    public static void challenge1(PrintWriter outWriter){
        int password = 0;
        int currValue = 50;
        String input = "input1.txt";
        try {
            BufferedReader br = new BufferedReader(new FileReader(input));
            String line;
            while((line = br.readLine()) != null){
                //parses input
                char dir = line.charAt(0);
                int dist;
                if(dir != 'R' && dir != 'L'){
                    System.out.println("Error in direction on: "+line);
                    continue;
                }
                try {
                    int n = line.substring(1).length();
                    dist = Integer.parseInt(line.substring(1));
                    if(n > 2){
                        while(n > 2){
                            dist = dist % (int)(Math.pow(10, n-1));
                            n--;
                        }
                    }
                    else{
                        dist = dist % 100;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error in distance on: "+line);
                    continue;
                }
                //now have accurate dir and dist
                if(dir == 'R'){
                    currValue += dist;
                }
                else if(dir == 'L'){
                    currValue -= dist;
                }
                if(currValue < 0){
                    currValue = 100 + currValue;
                }
                else if(currValue > 99){
                    currValue = currValue - 100;
                }
                //outWriter.println("The dial is rotated "+line+" to point at "+currValue);
                //check if 0
                if(currValue == 0){
                    password++;
                    //outWriter.println("0!!!!!!!!!!");
                }
            }
            outWriter.println("Challenge 1 password: "+ password+"\n");
            //close bufferedreader
            br.close();
        } catch (IOException e) {
            System.out.println("Something went wrong!");
        } 
    }
}