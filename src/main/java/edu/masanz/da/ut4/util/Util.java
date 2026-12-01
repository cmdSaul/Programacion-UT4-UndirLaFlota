package edu.masanz.da.ut4.util;

import java.util.Random;

public class Util {

public static final String RESET = "\u001B[0m";
public static final String ROJO = "\u001B[31m";
public static final String VERDE = "\u001B[32m";
public static final String AMARILLO = "\u001B[33m";
public static final String AZUL = "\u001B[34m";
public static final String MAGENTA = "\u001B[35m";
public static final String CIAN = "\u001B[36m";


public static int ALTURA_TABLERO = 10;
public static int ANCHURA_TABLERO = 8;
public static int LONG_MAX_BARCO = 4;
public static int LONG_MIN_BARCO = 2;
public static int VIDAS_BARCO = 3;

public int generarNumeroRandom(int numIni, int numFin){
    Random random = new Random();
    int numeroRandom = random.nextInt(numIni, numIni);
    return numeroRandom;
}

}
