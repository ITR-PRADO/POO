public class Character {
    private IAttackBehavior attackBehavior;
    private IMovementBehavior movementBehavior;
    private String name;

    public Character(String name, IAttackBehavior attackBehavior, IMovementBehavior movementBehavior) {
        this.name = name;
        this.attackBehavior = attackBehavior;
        this.movementBehavior = movementBehavior;
    }

    public void performAttack() {
        System.out.print(name + " está ");
        attackBehavior.attack();
    }

    public void performMove() {
        System.out.print(name + " está ");
        movementBehavior.move();
    }

    // Optionally, allow changing behaviors at runtime
    public void setAttackBehavior(IAttackBehavior attackBehavior) {
        this.attackBehavior = attackBehavior;
    }

    public void setMovementBehavior(IMovementBehavior movementBehavior) {
        this.movementBehavior = movementBehavior;
    }
}
