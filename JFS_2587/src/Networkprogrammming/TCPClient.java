package Networkprogrammming;

//It connects to a server, sends a message, receives a reply, and closes the connection.

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.IOException;
import java.net.Socket;
//Socket--Clientside
public class TCPClient {
	public static void main(String[] args) {
		try {
		//step1: connect to server
		Socket socket=new Socket("localhost",5000);//“Connect me to server running on my machine at port 5000”
		//localhost-our own Computer //if server not running-error
		
		PrintWriter writer=new PrintWriter(socket.getOutputStream(),true);
		/*This creates a stream to send data
		getOutputStream() → sends data to server
		true → auto flush (important, sends immediately)*/
		
		writer.println("Hello Server");//Sends message to server:
		
		//to read/receive data from server
		BufferedReader reader=new BufferedReader(new InputStreamReader(socket.getInputStream()));
		/*This creates a stream to receive data
		 * getInputStream() → reads data from server*/
		
		String response=reader.readLine();//Waits for server to send message
		
		System.out.println("server message :"+ response);
		
		socket.close();//Closes connection properly
			//Always close resources → good practice
	}catch (IOException e) {
		// TODO: handle exception
		e.printStackTrace();
	}
	}
}
