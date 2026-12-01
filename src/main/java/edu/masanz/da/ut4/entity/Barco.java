package edu.masanz.da.ut4.entity;

import edu.masanz.da.ut4.util.Util;

import java.util.Random;

public class Barco {
   private int fila;
   private int columna;
   private boolean esVertical;
   private int longitud;
   private int vidas;
   private String color;

    public Barco(int fila, int columna, boolean esVertical, int longitud, int vidas, String color) {
        this.fila = fila;
        this.columna = columna;
        this.esVertical = esVertical;

        if (longitud < Util.LONG_MIN_BARCO) {
            longitud = Util.LONG_MIN_BARCO;
        }else {
            longitud = Util.LONG_MAX_BARCO;
        }

        this.longitud = longitud;
        this.color = color;
        this.vidas = Util.VIDAS_BARCO;
    }

    public Barco() {
        Random generador = new Random();
        this.fila = generador.nextInt(0, Util.ALTURA_TABLERO);
        this.columna = generador.nextInt(0, Util.ANCHURA_TABLERO);
        if (generador.nextInt(0,2) == 0) {
            this.esVertical = true;
        }else {
            this.esVertical = false;
        }
        this.longitud = generador.nextInt(Util.LONG_MIN_BARCO, Util.LONG_MAX_BARCO);
    }

    public String toString() {
        ", longitud: \"" + longitud + "\"" +
        ", vidas: \"" + "\"" + vidas + "\"" +
        ", esVertical: \"" + "\"" + esVertical + "\"" +
        ", longitud: \"" + "\"" + longitud + "\"" +
        ", vidas: \"" + "\"" + vidas + "\"" +
        "}" + Util.RESET;
    }


    public boolean estaEn() {
        if (Barco)
    }

}
