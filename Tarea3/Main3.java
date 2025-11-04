public class Main3 {
    public static void main(String[] args) {
        // Create a Warrior character (SwordAttack, WalkingMovement)
        Character warrior = new Character("Guerrero", new SwordAttack(), new WalkingMovement());
        System.out.println("--- Guerrero ---");
        warrior.performAttack();
        warrior.performMove();

        // Create a Mage character (MagicAttack, WalkingMovement)
        Character mage = new Character("Mago", new MagicAttack(), new WalkingMovement());
        System.out.println("\n--- Mago ---");
        mage.performAttack();
        mage.performMove();

        // Create a FlyingWarrior (SwordAttack, FlyingMovement)
        Character flyingWarrior = new Character("Guerrero Volador", new SwordAttack(), new FlyingMovement());
        System.out.println("\n--- Guerrero Volador ---");
        flyingWarrior.performAttack();
        flyingWarrior.performMove();

        // Demonstrate changing behavior at runtime: Make the Warrior fly!
        System.out.println("\n--- Guerrero aprende a volar ---");
        warrior.setMovementBehavior(new FlyingMovement());
        warrior.performMove();

        // Make the Mage attack with a sword!
        System.out.println("\n--- Mago usa espada ---");
        mage.setAttackBehavior(new SwordAttack());
        mage.performAttack();
    }
}
