/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pentamester.es1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author shwak
 */
public class server {

    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(60000);
        Socket socket = server.accept();
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        String s1 = in.readLine();
        float f1 = Float.parseFloat(s1);
        String s2 = in.readLine();
        float f2 = Float.parseFloat(s2);
        String op = in.readLine();
        float result = 0;
        switch(op){
            case "+"->{
                result=f1+f2;
            }
            case "-"->{
                result=f1-f2;
            }
            case "*"->{
                result=f1*f2;
            }
            case "/"->{
                result=f1/f2;
            }
        }
        out.println(result);
        
        
        in.close();
        out.close();
        socket.close();
        server.close();
    }
}
