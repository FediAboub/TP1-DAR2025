package serverPackage;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Serveur en attente d'une connexion...");
            Socket socket = serverSocket.accept();
            System.out.println("Un client est connecté.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String message = in.readLine();
            int x = Integer.parseInt(message);
            int resultat = x * 5;
            out.println(resultat);

            in.close();
            out.close();
            socket.close();
            serverSocket.close();
            System.out.println("Connexion terminée, serveur fermé.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

