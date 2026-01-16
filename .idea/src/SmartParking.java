import java.util.Scanner;
import java.io.*;

public class SmartParking {

    static String[][] parking = new String[5][6];
    static final String FILE_NAME = "parking.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        loadFromFile();

        while (true) {
            System.out.println("\n--- SMART PARKING ---");
            System.out.println("1. Parko makinen");
            System.out.println("2. Largo makinen");
            System.out.println("3. Shfaq vendet e parkimit");
            System.out.println("4. Ruaj dhe dil");
            System.out.print("Zgjidh: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                parkCar(sc);
            }
            else if (choice == 2) {
                removeCar(sc);
            }
            else if (choice == 3) {
                showParking();
            }
            else if (choice == 4) {
                saveToFile();
                System.out.println("Te dhenat u ruajten. Programi u mbyll.");
                break;
            }
            else {
                System.out.println("Zgjedhje e gabuar!");
            }
        }
    }

    // Inicializimi i parkingut bosh
    static void initParking() {
        for (int i = 0; i < parking.length; i++) {
            parking[i][0]= String.valueOf(i + 1);
            parking[i][1]= "FREE";
            parking[i][2]= "-";
            parking[i][3]= "-";
            parking[i][4]= "0";
            parking[i][5]= "0";
        }
    }

    // Parko makine
    static void parkCar(Scanner sc) {
        System.out.print("Vendos targen: ");
        String plate = sc.nextLine();

        for (int i = 0; i < parking.length; i++) {
            if (parking[i][1].equals("FREE")) {
                parking[i][1] = "BUSY";
                parking[i][2] = plate;
                parking[i][3] = String.valueOf(System.currentTimeMillis());
                System.out.println("Makina u parkua ne vendin " + parking[i][0]);
                return;
            }
        }
        System.out.println("Nuk ka vende te lira!");
    }


    static void removeCar(Scanner sc) {
        System.out.print("Vend parkimi: ");
        int v = sc.nextInt() - 1;

        if (v < 0 || v >= parking.length) {
            System.out.println("Vend i pavlefshem!");
            return;
        }

        if (parking[v][1].equals("FREE")) {
            System.out.println("Ky vend eshte bosh!");
            return;
        }

        long inTime = Long.parseLong(parking[v][3]);
        long outTime = System.currentTimeMillis();
        long minutes = (outTime - inTime) / 60000;

        parking[v][4] = String.valueOf(minutes);

        if (minutes > 60) {
            parking[v][5] = "10"; // gjoba
        }

        System.out.println("Koha parkimit: " + minutes + " minuta");
        System.out.println("Gjoba: " + parking[v][5] + " EUR");

        parking[v][1] = "FREE";
        parking[v][2] = "-";
        parking[v][3] = "-";
    }


    static void showParking() {
        System.out.println("\nVend | Status | Targa");
        for (int i = 0; i < parking.length; i++) {
            System.out.println(
                    parking[i][0] + " | " +
                            parking[i][1] + " | " +
                            parking[i][2]
            );
        }
    }


    static void saveToFile() {
        try (PrintWriter pw = new PrintWriter(FILE_NAME)) {
            for (int i = 0; i < parking.length; i++) {
                pw.println(String.join(";", parking[i]));
            }
        } catch (Exception e) {
            System.out.println("Gabim gjate ruajtjes");
        }
    }


    static void loadFromFile() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            initParking();
            return;
        }

        try (Scanner sc = new Scanner(file)) {
            int i = 0;
            while (sc.hasNextLine() && i < parking.length) {
                parking[i] = sc.nextLine().split(";");
                i++;
            }
        } catch (Exception e) {
            System.out.println("Gabim ne leximin e file");
            initParking();
        }
    }
}
