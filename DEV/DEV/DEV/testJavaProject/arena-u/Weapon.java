// Representa un arma que puede usar el jugador
public class Weapon {
    private String name;  // nombre del arma
    private int damage;   // daño que hace

    public Weapon(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }
}
