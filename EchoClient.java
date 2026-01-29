import java.io.*;
import java.net.*;
import java.util.*;



public class EchoClient{
    Scanner userInput = new Scanner(System.in);
  int input;
    int a,b;

public Calobject menu(){
    System.out.println("======Please Select option=======");
    System.out.println("Addtion 1");
    System.out.println("Subtraction 2");
    System.out.println("Multiplication 3");
    System.out.println("Divison 4");
    System.out.println("Exit 5");
    System.out.println("==================================");
    input = userInput.nextInt();
  

   if (input >= 1 && input <= 4){
        System.out.println("Enter first number");
        a = userInput.nextInt();
        System.out.println("Enter second number");
        b = userInput.nextInt();
        return new Calobject(a,b,input); 


    }
else {
    System.out.println("Goodbye");
    return null;
}
    
}


public static void main (String[] args) throws IOException , ClassNotFoundException{

if(args.length != 2){
    System.err.println("Usage: java EchoClient <host name> <portnumber>");
    System.exit(1);
}

String hostName = args[0];
int portNumber = Integer.parseInt(args[1]);


try(
    Socket echoSocket = new Socket(hostName ,portNumber);
    ObjectOutputStream outobject = new ObjectOutputStream (echoSocket.getOutputStream());
    ObjectInputStream inObject = new ObjectInputStream(echoSocket.getInputStream());
    )
{
 
            EchoClient client = new EchoClient();
            while (true) {
                Calobject request = client.menu();

                if (request == null) {
                    break;
                }
                outobject.writeObject(request);
                outobject.flush();

              int result =  (Integer) inObject.readObject();
              System.out.println("Result:" + result);  
            }

        
            
        

}
catch(UnknownHostException e){
    System.err.println("Dont know about the host"+ hostName);
    System.exit(1);
} 
}


}

class Calobject implements Serializable {
    int a;
    int b;
    int input;
    public Calobject (int a, int b, int input){
        this.a = a;
        this.b = b;
        this.input = input;
     

    }

}