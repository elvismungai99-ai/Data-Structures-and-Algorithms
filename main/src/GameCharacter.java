import java.util.Locale;
import java.util.Scanner;

public class GameCharacter {
    private double health;
    private double energy;
    private final double maxHealth;
    private final double maxEnergy;

    public GameCharacter (double maxEnergy, double maxHealth){
        this.maxEnergy = maxEnergy;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.energy = maxEnergy;
    }

    public void updateHealth(double amount){
        health += amount;

        if (health > maxHealth) health = maxHealth;
        if (health < 0 ) health = 0;

        System.out.println("Health updated.current: " + health + "/" + maxHealth);
        }

        public boolean useEnergy(double cost) {
        if (energy >= cost) {
            energy -= cost;

            System.out.println("Action successful! Energy left: " + energy);
            return true;
        }
            System.out.println("Action failed! Not enough energy (" + energy + "left).");
        return false;
    }

    public void restoreEnergy(double amount) {
        energy += amount;
        if (energy > maxEnergy) energy = maxEnergy;
        if (energy < 0 ) energy = 0;
        System.out.println("Energy restored. current: " + energy + "/" + maxEnergy);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("enter character Max Health");
        double h = input.nextDouble();
        System.out.print("enter character max energy");
        double e = input.nextDouble();

        if (h <= 0 || e <= 0) {
            System.out.println("Error: Max Health and Energy must be greater than zero: ");
            input.close();
            return;
        }

        GameCharacter hero = new GameCharacter(h,e);

        System.out.print("enter healing amount: ");
        hero.updateHealth(input.nextDouble());

        System.out.print("enter energy cost for an ability: ");
        hero.useEnergy(input.nextDouble());

        input.close();
    }
}
