import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.InetSocketAddress;

public class Main {
    static String[] transaksi = new String[10]; // ARRAY
    static int index = 0;
    static int saldo = 0;

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/", exchange -> {
            File file = new File("web/index.html");
            byte[] response = java.nio.file.Files.readAllBytes(file.toPath());
            exchange.sendResponseHeaders(200, response.length);
            OutputStream os = exchange.getResponseBody();
            os.write(response);
            os.close();
        });

        server.start();
        System.out.println("Server berjalan di http://localhost:8080");
    }

    // METHOD tambah saldo
    public static void tambahSaldo(int jumlah) {
        saldo += jumlah;
        transaksi[index++] = "Pemasukan: " + jumlah;
    }

    // METHOD kurangi saldo (PENGURANGAN)
    public static void kurangiSaldo(int jumlah) {
        if (jumlah <= saldo) { // PERCABANGAN
            saldo -= jumlah;
            transaksi[index++] = "Pengeluaran: " + jumlah;
        } else {
            System.out.println("Saldo tidak cukup!");
        }
    }
}