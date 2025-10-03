/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pentamester.es1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import javax.swing.JOptionPane;

/**
 *
 * @author shwak
 */
public class client {

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("127.0.0.1", 60000);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        
        
        out.println(JOptionPane.showInputDialog("Inserire il primo numero"));
        out.println(JOptionPane.showInputDialog("Inserire il secondo numero"));
        out.println(JOptionPane.showInputDialog("Inserire operazione (* / + -)"));
        String serverMsgRisultato = in.readLine();
        JOptionPane.showMessageDialog(null, serverMsgRisultato);  
        
        
        in.close();
        out.close();
        socket.close();
        
    }
}
