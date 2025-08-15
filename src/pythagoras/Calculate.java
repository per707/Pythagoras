/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pythagoras;

/**
 *
 * @author 344_09
 */
public class Calculate {

    private double a, b, c;

    public Calculate() {
        this.a = 0.0;
        this.b = 0.0;
        this.c = 0.0;
    }

    public double geta() {
        return this.a;
    }

    public double getb() {
        return this.b;
    }

    public double getc() {
        return this.c;
    }

    public void SetA(double a) {
        this.a = a;
    }

    public void SetB(double b) {
        this.b = b;
    }

    public void calArea() {
        try {
            double x = Math.pow(a, 2) + Math.pow(b, 2);
            this.c = Math.sqrt(x);
        } 
        catch (Exception e) {
            System.out.println("Error : "+e.getMessage());
        }

    }
}
