/**
 * Author: David Sparks
 * Date: 10/05/2025
 * Program: Homework02 – Colors (RGB)
 * Description: Class to hold an RGB triplet and HEX string.
 */

package com.example.dsparks_homework02_program1;

public class ColorInfo {
    private int r, g, b;
    private String hex;

    public ColorInfo(int r, int g, int b, String hex) {
        this.r = r;
        this.g = g;
        this.b = b;
        this.hex = hex;
    }

    public int getR() { return r; }
    public int getG() { return g; }
    public int getB() { return b; }
    public String getHex() { return hex; }
}
