/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p05;

/**
 *
 * @author ASUS
 */
public final class KonverterSuhu {

    private KonverterSuhu() {
        // kelas utilitas
    }

    /* Celsius ke Fahrenheit. */
    public static double keFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    /* Celsius ke Kelvin. */
    public static double keKelvin(double celsius) {
        return celsius + 273.15;
    }

    /* Celsius ke Reamur. */
    public static double keReamur(double celsius) {
        return celsius * 4 / 5;
    }
}
