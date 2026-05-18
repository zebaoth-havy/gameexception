public class slime extends opponent {

    public slime() {

        super("Slime Asam", 50);
    }

    @Override
    public void suaraKhas() {

        System.out.println(
                "Slime: blup blup blup!"
        );
    }

    @Override
    public void specialAttack() {

        System.out.println(
                this.opponentName +
                " jumps and throws acid! Player -15 HP"
        );
    }
}