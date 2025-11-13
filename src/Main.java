public class Main {
    public static void main(String[] args) {
        int vasyaAge = 55;
        int katyaAge = 55;
        int mishaAge =55;

        int min = -1;
        int middle = -1;
        int max = -1;

        if (vasyaAge >= katyaAge && vasyaAge >= mishaAge) {
            max = vasyaAge;
        } else if (vasyaAge <= katyaAge && vasyaAge <= mishaAge) {
            min = vasyaAge;
        } else {
            middle = vasyaAge;
        }

        if (katyaAge >= vasyaAge && katyaAge >= mishaAge && max == -1) {
            max = katyaAge;
        } else if (katyaAge <= vasyaAge && katyaAge <= mishaAge && min == -1) {
            min = katyaAge;
        } else {
            middle = katyaAge;
        }

        if (mishaAge >= vasyaAge && mishaAge >= katyaAge && max == -1) {
            max = mishaAge;
        } else if (mishaAge <= vasyaAge && mishaAge <= katyaAge && min == -1) {
            min = mishaAge;
        } else {
            middle = mishaAge;
        }


        System.out.println("Minimum age " + min);
        System.out.println("Middle age: " + middle);
        System.out.println("Maximum age: " + max);
        System.out.println("ХУЙ");



    }
}
