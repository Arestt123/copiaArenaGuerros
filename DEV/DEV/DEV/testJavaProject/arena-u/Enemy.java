// Un enemigo que ataca al jugador periódicamente
public class Enemy extends Thread {
    private Player player;
    private String enemyName; // cambiamos el nombre para no chocar con Thread.getName()
    private int attackPower;
    private int attacks;
    private int hp;

    public Enemy(Player player, String enemyName, int attackPower, int attacks) {
        this.player = player;
        this.enemyName = enemyName;
        this.attackPower = attackPower;
        this.attacks = attacks;
        this.hp = 50; // cada enemigo inicia con 50 de vida
    }

    @Override
    public void run() {
        for (int i = 0; i < attacks; i++) {
            if (!player.isAlive()) {
                System.out.println(enemyName + " ve que el jugador ya está muerto y deja de atacar.");
                break;
            }

            player.takeDamage(attackPower, enemyName);

            try {
                Thread.sleep(500); // tiempo entre ataques
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(enemyName + " fue interrumpido.");
            }
        }
        System.out.println(enemyName + " terminó sus ataques.");
    }

    public synchronized void takeDamage(int amount) {
        hp -= amount;
        System.out.println(enemyName + " recibe " + amount + " de daño. Vida restante: " + hp);
        if (hp <= 0) {
            System.out.println(enemyName + " ha sido derrotado.");
            this.interrupt();
        }
    }

    public String getEnemyName() {
        return enemyName;
    }

    public boolean isAliveEnemy() {
        return hp > 0;
    }
}
