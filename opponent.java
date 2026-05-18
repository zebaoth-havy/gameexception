public abstract class opponent {

    protected String opponentName;
    protected int healthPoint;

    public opponent(String name, int hp) {

        this.opponentName = name;
        this.healthPoint = hp;
    }

    public void sustainDamage(int damage) {

        this.healthPoint -= damage;

        System.out.println(
                this.opponentName +
                " terkena basic attack. Sisa HP: " +
                this.healthPoint
        );
    }

    public void attack() {

        System.out.println(
                this.opponentName +
                " melakukan physical attack! Player -10 HP"
        );
    }

    public void attack(String magicElement) {

        System.out.println(
                this.opponentName +
                " menggunakan magic " +
                magicElement +
                "! Player -30 HP"
        );
    }

    public abstract void suaraKhas();

    public abstract void specialAttack();
}