/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.boot.SpringApplication
 *  org.springframework.boot.autoconfigure.SpringBootApplication
 */
package com.clubfutbol;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClubFutbolApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClubFutbolApplication.class, (String[])args);
        System.out.println("===========================================");
        System.out.println("\u2705 Aplicaci\u00f3n iniciada exitosamente");
        System.out.println("===========================================");
        System.out.println("\ud83c\udf10 Accede a la aplicaci\u00f3n en: http://localhost:8080");
        System.out.println("===========================================");
        System.out.println("\ud83d\udcdd NOTA: La aplicaci\u00f3n inicia sin datos.");
        System.out.println("   Puedes crear clubes, jugadores, entrenadores");
        System.out.println("   y competiciones desde la interfaz web.");
        System.out.println("===========================================");
    }
}
