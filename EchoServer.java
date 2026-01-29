import java.io.*;
import java.net.*;

public class EchoServer implements CalcInterface{

    public static void main (String[] args) throws IOException{

int a;
int b;
int result = 0;
     if(args.length != 1 ){
        System.out.println("usage: java EchoServer <port number>");
        System.exit(1);
     }
     int portNumber = Integer.parseInt(args[0]);
     
     try (
         ServerSocket serverSocket = new ServerSocket(Integer.parseInt(args[0]));
         Socket clientSocket = serverSocket.accept();

         // PrintWriter out = new PrintWriter(clientSocket.getOutputStream(),true);
         // BufferedReader in = new BufferedReader(
         // new InputStreamReader(clientSocket.getInputStream()));     

        ObjectInputStream inObject = new ObjectInputStream(clientSocket.getInputStream());
      ObjectOutputStream outObject = new ObjectOutputStream(clientSocket.getOutputStream());
  
     )


     {
        System.out.println("Client connected");

            while (true) {
                Calobject request = (Calobject) inObject.readObject();
                a = request.a;
                b = request.b;
                EchoServer echo = new EchoServer();

                switch(request.input){
                  case 1: 
                  result = echo.plus(a, b);
                  break;
                  case 2:
                  result= echo.minus(a,b);
                  break;
                  case 3:
                  result = echo.multiply(a, b);
                  break;
                  case 4:
                  result = echo.divide(a, b);                  
                  
                }
                    outObject.writeObject(result);
                   outObject.flush();
     

                System.out.println(
                    "Received -> choice: " + request.input +
                    ", a: " + request.a +
                    ", b: " + request.b
                );
            }
     }
      catch (Exception e) {
        System.out.println("Exception caught when trying to listen on port"+portNumber + " or listening for a connection");
      System.out.println(e.getMessage());
     }
    } 

    public int  plus(int a, int b){
     return a + b;
    }   
      public  int minus(int a, int b){
      return a - b;
    }   
      public  int multiply(int a, int b){
      return a * b;
    }   
      public int divide(int a, int b){
      return a / b;
    }   
  }