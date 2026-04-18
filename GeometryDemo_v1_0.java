package sif.geometry.ui;

import java.util.Scanner;
import sif.geometry.generalshapes.Circle;
import sif.geometry.generalshapes.Rectangle;

public class GeometryDemo_v1_0 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Geometry Demo v1.0");
        System.out.println("by Ushaim");
        System.out.println("======================");
        System.out.println("Pilih salah satu bangun geometri berikut:");
        System.out.println("1. Lingkaran");
        System.out.println("2. Persegi panjang");
        System.out.print("Pilihan: ");
        int pilihan = scanner.nextInt();
        System.out.println();

        switch (pilihan) {
            case 1:
                Circle lingkaran = new Circle();

                System.out.println("Dimensi lingkaran");
                System.out.println("-----------------");
                System.out.print("Masukkan radius (m): ");
                double radius = scanner.nextDouble();

                lingkaran.setRadius(radius);

                System.out.printf("Radius: %.2f m \n", lingkaran.getRadius());
                System.out.printf("Luas: %.2f m2 \n", lingkaran.getLuas());
                System.out.printf("Keliling: %.2f m \n", lingkaran.getKeliling());

                break;

            case 2:
                Rectangle pp = new Rectangle();

                System.out.println("Dimensi persegi panjang");
                System.out.println("-----------------------");
                System.out.print("Masukkan panjang (m): ");
                double length = scanner.nextDouble();
                System.out.print("Masukkan lebar (m): ");
                double width = scanner.nextDouble();

                pp.setPanjang(length);
                pp.setLebar(width);

                System.out.printf("Panjang: %.2f m \n", pp.getPanjang());
                System.out.printf("Lebar: %.2f m \n", pp.getLebar());
                System.out.printf("Luas: %.2f m2 \n", pp.getLuas());
                System.out.printf("Keliling: %.2f m \n", pp.getKeliling());

                break;

            default:
                System.out.println("Pilihan anda tidak valid.");

                break;
            }
        scanner.close();
    }
}