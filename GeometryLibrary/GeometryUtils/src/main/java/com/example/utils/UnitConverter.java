package com.example.utils;

public class UnitConverter {
    private static final double CM_IN_M = 100.0;
    public static double cmToM(double cm) { return cm / CM_IN_M; }
    public static double mToCm(double m) { return m * CM_IN_M; }
    public static double m2ToCm2(double m2) { return m2 * 10_000.0; }
}
