public class dimitrescu extends opponent
implements abletoloot {

    public dimitrescu() {

        super("Lady Dimitrescu", 700);
    }

    @Override
    public void suaraKhas() {

        System.out.println(
                "Lady Dimitrescu: Welcome, dear guest..."
        );
    }

    @Override
    public void specialAttack() {

        System.out.println(
                this.opponentName +
                " slashes with giant claws! Player -70 HP"
        );
    }

    @Override
    public void dropitem() {

        System.out.println(
                this.opponentName +
                " dropped Vampire Dagger"
        );
    }
}