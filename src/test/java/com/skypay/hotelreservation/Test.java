package com.skypay.hotelreservation;

import com.skypay.hotelreservation.entities.RoomType;
import com.skypay.hotelreservation.service.Service;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Test {
    public static void main(String[] args) {
        Service service = new Service();

        // Étape 1 : Créer les 3 chambres
        service.setRoom(1, RoomType.STANDARD, 1000);
        service.setRoom(2, RoomType.JUNIOR, 2000);
        service.setRoom(3, RoomType.SUITE, 3000);

        // Étape 2 : Créer les 2 utilisateurs
        service.setUser(1, 5000);
        service.setUser(2, 10000);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        try {
            Date checkIn = sdf.parse("30/06/2026");
            Date checkOut = sdf.parse("07/07/2026");
            service.bookRoom(1, 2, checkIn, checkOut); // 7 nuits → 14000 > 5000 → échoue
        } catch (Exception e) {
            System.out.println("Échec réservation (solde insuffisant attendu) : " + e.getMessage());
        }

        try {
            Date checkIn = sdf.parse("07/07/2026");
            Date checkOut = sdf.parse("30/06/2026");
            service.bookRoom(1, 2, checkIn, checkOut); // dates inversées → échoue
        } catch (Exception e) {
            System.out.println("Échec réservation (dates invalides attendu) : " + e.getMessage());
        }

        try {
            Date checkIn = sdf.parse("07/07/2026");
            Date checkOut = sdf.parse("08/07/2026");
            service.bookRoom(1, 1, checkIn, checkOut); // 1 nuit → 1000 ≤ 5000 → réussit
            System.out.println("Réservation réussie : User 1 → Room 1 (1 nuit)");
        } catch (Exception e) {
            System.out.println("Échec inattendu : " + e.getMessage());
        }

        try {
            Date checkIn = sdf.parse("07/07/2026");
            Date checkOut = sdf.parse("09/07/2026");
            service.bookRoom(2, 1, checkIn, checkOut); // chevauchement → échoue
        } catch (Exception e) {
            System.out.println("Échec réservation (chevauchement attendu) : " + e.getMessage());
        }

        try {
            Date checkIn = sdf.parse("07/07/2026");
            Date checkOut = sdf.parse("08/07/2026");
            service.bookRoom(2, 3, checkIn, checkOut); // 1 nuit → 3000 ≤ 10000 → réussit
            System.out.println("Réservation réussie : User 2 → Room 3 (1 nuit)");
        } catch (Exception e) {
            System.out.println("Échec inattendu : " + e.getMessage());
        }

        // Étape finale : Modifier la chambre 1 (ne doit pas affecter les bookings existants)
        service.setRoom(1, RoomType.SUITE, 10000);

        // Affichages demandés pour les screenshots
        System.out.println("\n\n=== RÉSULTAT FINAL ===");
        System.out.println("printAll() :");
        service.printAll();

        System.out.println("\n\nprintAllUsers() :");
        service.printAllUsers();
    }
}