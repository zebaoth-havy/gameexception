import java.util.Scanner;

public class Athanor {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        opponent[] gelombangMonster = new opponent[3];

        gelombangMonster[0] = new slime();
        gelombangMonster[1] = new dragon();
        gelombangMonster[2] = new slime();

        System.out.println("=================================");
        System.out.println("       WELCOME TO ATHANOR");
        System.out.println("=================================\n");

        System.out.println("Warning! A group of monsters blocks your path!");

        boolean isBermain = true;

        // Game Loop
        while (isBermain) {

            try {

                System.out.println("\n--- MONSTER STATUS ---");

                // Menampilkan daftar monster
                for (int i = 0; i < gelombangMonster.length; i++) {

                    System.out.println(
                        (i + 1) + ". "
                        + gelombangMonster[i].opponentName
                        + " (HP: "
                        + gelombangMonster[i].healthPoint
                        + ")"
                    );
                }

                System.out.println("4. Run from battle");

                System.out.print(
                    "\nChoose target to attack (1/2/3) or 4 to run: "
                );

                int pilihanTarget = input.nextInt();

                // Keluar game
                if (pilihanTarget == 4) {

                    System.out.println("\nYou escaped from the battle...");

                    isBermain = false;
                    continue;
                }

                // Validasi target
                if (pilihanTarget < 1 || pilihanTarget > 3) {

                    System.out.println("Invalid target!");
                    continue;
                }

                System.out.print("Masukkan kekuatan serangan Anda (10-100): ");

                int power = input.nextInt();

                // VALIDASI POWER
                if (power < 10 || power > 100) {

                    throw new deathtargetException(
                        "Kekuatan serangan harus di antara 10 sampai 100!"
                    );
                }

                System.out.println("\n>>> HASIL SERANGAN ANDA <<<");

                int indeksMonster = pilihanTarget - 1;

                // Monster menerima damage
                gelombangMonster[indeksMonster]
                        .sustainDamage(power);

                // Counter attack monster
                System.out.println("\n>>> SERANGAN BALIK MONSTER <<<");

                System.out.println("1. Physical Attack");
                System.out.println("2. Magic Attack");
                System.out.println("3. Special Attack");

                System.out.print("Choose attack type: ");

                int tipeSerangan = input.nextInt();

                if (tipeSerangan == 2) {

                    gelombangMonster[indeksMonster]
                            .attack("Dark Flame");

                } else if (tipeSerangan == 3) {

                    gelombangMonster[indeksMonster]
                            .specialAttack();

                } else {

                    gelombangMonster[indeksMonster]
                            .attack();
                }

                System.out.println("---------------------------------");

            } catch (java.util.InputMismatchException e) {

                System.out.println(
                    "ERROR INPUT: Anda harus memasukkan ANGKA!"
                );

                input.nextLine();

            } catch (deathtargetException e) {

                System.out.println(
                    "KESALAHAN GAME: " + e.getMessage()
                );

            } catch (Exception e) {

                System.out.println(
                    "Terjadi kesalahan sistem: "
                    + e.getMessage()
                );
            }
        }

        input.close();
    }
}