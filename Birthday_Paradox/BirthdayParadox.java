package Birthday_Paradox;

public class BirthdayParadox {
    int numPeople;
    int numTrial;

    public BirthdayParadox(int numPeople, int numTrial) {
        this.numPeople = numPeople;
        this.numTrial = numTrial;
    }

    int[] generateBirthdays() {
        int[] Birthdays = new int[numPeople];
        for (int i = 0; i < numPeople; i++) {
            Birthdays[i] = (int) (Math.random() * 365) + 1;
        }
        return Birthdays;
    }

    boolean hasDuplicates(int[] Birthdays) {
        for (int i = 0; i < Birthdays.length; i++) {
            for (int j = i + 1; j < Birthdays.length; j++) {
                if (Birthdays[i] == Birthdays[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    double runExperiment(){
        int count = 0;
        for(int t = 0; t < numTrial; t++){
            int[] Birthdays = generateBirthdays();
            if(hasDuplicates(Birthdays)){
                count++;
            }
        }
        return (double) count/ numTrial;
    }
}
