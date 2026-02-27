import java.net.InetAddress;
import java.util.Scanner;
public class Pemrogstream {
    public static void main(String[] args) {
        System.out.println("Masukkan IP Awal");
        Scanner scan = new Scanner(System.in);
        String ipAwal = scan.nextLine();
        System.out.println("Masukkan IP Akhir");
        Scanner scan2 = new Scanner(System.in);
        String ipAkhir = scan2.nextLine();
        String[] b = ipAwal.split("\\.");
        System.out.println("blok1 " + b[0]);
        System.out.println("blok2 " + b[1]);
        System.out.println("blok3 " + b[2]);
        System.out.println("blok4 " + b[3]);
        int awal = Integer.parseInt(b[3]);
        String[] c = ipAkhir.split("\\.");
        System.out.println("blok1 " + c[0]);
        System.out.println("blok2 " + c[1]);
        System.out.println("blok3 " + c[2]);
        System.out.println("blok4 " + c[3]);
        int akhir = Integer.parseInt(c[3]);

        for(int i = awal; i <= akhir; ++i) {
            System.out.println("cek ip " + b[0] + "." + b[1] + "." + b[2] + "." + i);
            String ip = b[0] + "." + b[1] + "." + b[2] + "." + i;

            try {
                InetAddress ia = InetAddress.getByName(ip);
                boolean status = ia.isReachable(3000);
                if (status) {
                    System.out.println(ip + " Host dapat dijangkau");
                } else {
                    System.out.println("Host tidak dapat dijangkau");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
}