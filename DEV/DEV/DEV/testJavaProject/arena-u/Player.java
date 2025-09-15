// Representa al jugador en la arena
public class Player {
    private int hp;        // vida del jugador
    private Weapon weapon; // arma equipada

    // Constructor: inicializa la vida y el arma
    public Player(int hp, Weapon weapon) {
        this.hp = hp;
        this.weapon = weapon;
    }

    // Método sincronizado para que varios hilos no modifiquen hp a la vez
    public synchronized void takeDamage(int amount, String attacker) {
        System.out.println(attacker + " ataca y hace " + amount + " de daño.");
        hp -= amount;
        System.out.println("-> Vida del jugador: " + hp);
    }

    // Atacar a un enemigo usando el arma equipada
    public void attackEnemy(Enemy enemy) {
        int damage = weapon.getDamage();
        System.out.println("Jugador ataca con " + weapon.getName() + " y causa " 
                           + damage + " de daño a " + enemy.getEnemyName());
        enemy.takeDamage(damage);
    }

    public synchronized boolean isAlive() {
        return hp > 0;
    }

    public synchronized int getHp() {
        return hp;
    }

    public Weapon getWeapon() {
        return weapon;
    }
}

