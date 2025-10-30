

import java.net.*;
import java.io.*;

public class Server {
    public void run() throws IOException{
        int port= 8010;
        try{
            ServerSocket serverSocket=new ServerSocket(port);
            serverSocket.setSoTimeout(10000);

            while(true){
                System.out.println("Socket is running on port"+ port);
                Socket acceptedConnection=serverSocket.accept();
                System.out.println("Connection established from client"+acceptedConnection.getRemoteSocketAddress());
                PrintWriter toClient=new PrintWriter(acceptedConnection.getOutputStream());
                BufferedReader fromClient=new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));
                toClient.println("Hello frfom the server");
                toClient.close();
                fromClient.close();
                acceptedConnection.close();
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
    }
    public static void main(String args[]){
        Server server=new Server();
        try{
            server.run();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}