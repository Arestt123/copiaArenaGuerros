import java.util.Scanner;

// Clase principal para ejecutar la simulación
public class GameMain {
    public static void main(String[] args) {
        System.out.println("=== Arena de Guerreros con Armas (Unidad 1: Concurrencia) ===");

        // Crear opciones de armas
        Weapon sword = new Weapon("Espada legendaria", 20);
        Weapon bow = new Weapon("Arco largo", 15);
        Weapon axe = new Weapon("Hacha de guerra", 25);

        // Preguntar al jugador cuál arma quiere
        Scanner scanner = new Scanner(System.in);
        System.out.println("Elige tu arma:");
        System.out.println("1. " + sword.getName() + " (daño: " + sword.getDamage() + ")");
        System.out.println("2. " + bow.getName() + " (daño: " + bow.getDamage() + ")");
        System.out.println("3. " + axe.getName() + " (daño: " + axe.getDamage() + ")");
        System.out.print("Opción: ");

        int choice = scanner.nextInt();
        Weapon chosenWeapon;

        switch (choice) {
            case 1 -> chosenWeapon = sword;
            case 2 -> chosenWeapon = bow;
            case 3 -> chosenWeapon = axe;
            default -> {
                System.out.println("Opción inválida, se asigna por defecto la Espada.");
                chosenWeapon = sword;
            }
        }

        // Crear jugador con arma escogida y 100 de vida
        Player player = new Player(100, chosenWeapon);

        System.out.println("Has elegido: " + chosenWeapon.getName());

        // Crear enemigos
        Enemy e1 = new Enemy(player, "Ronaldo", 15, 5);
        Enemy e2 = new Enemy(player, "Alejandro", 10, 7);
        Enemy e3 = new Enemy(player, "Aristides", 9, 8);
        Enemy e4 = new Enemy(player, "Monstruo", 15, 1);
        
        
        

        // Iniciar hilos enemigos
        e1.start();
        e2.start();
        e3.start();
        e4.start();

        // Mientras el jugador y los enemigos estén vivos, el jugador también contraataca
        while (player.isAlive() && (e1.isAliveEnemy() || e2.isAliveEnemy() || e3.isAliveEnemy() || e4.isAliveEnemy())) {
            if (e1.isAliveEnemy()) {
                player.attackEnemy(e1);
            }
            if (e2.isAliveEnemy()) {
                player.attackEnemy(e2);
            }
            if (e3.isAliveEnemy())
            player.attackEnemy(e3);

            if (e4.isAliveEnemy());
            player.attackEnemy(e4);

            try {
                Thread.sleep(1000); // tiempo entre ataques del jugador
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Esperar a que terminen los enemigos
        try {
            e1.join();
            e2.join();
            e3.join();
            e4.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Mostrar resultado final
        if (player.isAlive()) {
            System.out.println("El jugador sobrevivió con " + player.getHp() + " puntos de vida.");
        } else {
            System.out.println("El jugador ha sido derrotado en la arena.");
        }

        System.out.println("Fin de la simulación.");
    }
}
