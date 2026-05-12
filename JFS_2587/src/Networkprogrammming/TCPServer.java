package Networkprogrammming;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/*
 * 1. Create a ServerSocket and we need specify the port 5000
2. Accept client connection
3. Read data from client
 using BufferedREader, InputStreamReader
4. Send response to the clilent by using PrintWriter
5. Close resources.
 * 
 * 
 * */
public class TCPServer {
/*Server → waits
Client → connects
Server → accepts connection
Client → sends "HelloServer"
Server → reads message
Server → sends "Hello from Server"*/	
	public static void main(String[] args) {
		
		try {
		ServerSocket server=new ServerSocket(5000);
		//Starts a server//Listens on port 5000
		
		//accept client connection
		Socket socket=server.accept();
		/*Server waits (blocks) here until a client connects
		When client connects → connection is established*/
		
		InputStream input=socket.getInputStream();
		InputStreamReader inputstreamreader=new InputStreamReader(input);
		BufferedReader reader1=new BufferedReader(inputstreamreader);
		/*InputStream → raw bytes
		InputStreamReader → converts bytes → characters
		BufferedReader → reads text easily*/
		String message=reader1.readLine();
		/*Server waits until client sends data
		💡 Important:
		Works because client used println()
		Reads one line of text*/
		System.out.println("Client Message: " + message);
		
		//Send response to client
		PrintWriter writer=new PrintWriter(socket.getOutputStream(),true);
		/*Creates output stream to send data
		 * true → auto flush (very important)
		 */
		
		writer.write("hello from server");
		
		socket.close();
		server.close();
		//💡 Why?
		//Frees memory
		//Avoids port locking
		}catch (IOException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
	
	
	}

}
