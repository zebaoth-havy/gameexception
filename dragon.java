public class dragon extends opponent
implements canfly, abletoloot {

    public dragon() {

        super("Toothless", 500);
    }

    @Override
    public void suaraKhas() {

        System.out.println(
                "Dragon: ROOOAAARRR!!!"
        );
    }

    @Override
    public void specialAttack() {

        System.out.println(
                this.opponentName +
                " spits fire from the air! Player -50 HP"
        );
    }

    @Override
    public void blastoff() {

        System.out.println(
                this.opponentName +
                " flies way up high! Hard to hit fr."
        );
    }

    @Override
    public void blowattack() {

        System.out.println(
                this.opponentName +
                " dives down from the sky like crazy! Player -80 HP"
        );
    }

    @Override
    public void dropitem() {

        System.out.println(
                this.opponentName +
                " dropped Dragon Scale"
        );
    }
}