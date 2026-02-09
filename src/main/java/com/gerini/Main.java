package com.gerini;

public class Main {
    public static void main(String[] args) {
        ContoBancario conto1 = new ContoBancario("IT1234567890", 1000.0);
        System.out.println("Saldo iniziale: " + conto1.getSaldo());

        try {
            conto1.preleva(200.0);
            System.out.println("Saldo dopo prelievo: " + conto1.getSaldo());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            conto1.deposita(500.0);
            System.out.println("Saldo dopo deposito: " + conto1.getSaldo());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}