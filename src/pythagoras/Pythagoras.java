/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pythagoras;

import java.util.Scanner;

/**
 *
 * @author 344_09
 */
public class Pythagoras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Calculate pytha = new Calculate();
        Present leo = new Present();
        Scanner scan = new Scanner(System.in);

        try {
            System.out.print("Ente a side :");
            pytha.SetA(scan.nextDouble());
            System.out.print("Ente b side :");
            pytha.SetB(scan.nextDouble());
        } 
        catch (Exception e) {
            System.out.println("Error : "+e.getMessage());
        }
        pytha.calArea();
        System.out.println("" + leo.PresentArea(pytha));
    }

}
