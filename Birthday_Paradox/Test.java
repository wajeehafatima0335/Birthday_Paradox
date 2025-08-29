package Birthday_Paradox;

public class Test {
    public static void main (String[]args){
        int[] groupSize = {55,666,54,33,77,899,90,55,77,66,34,43,678,79,543,55,12,334,66,55,77,88,};
        int trials = 10000;

        for(int n: groupSize) {
            BirthdayParadox BP = new BirthdayParadox(n, trials);
            double Probability =  BP.runExperiment();
            System.out.println(" Group size " + n + " : Probability " + Probability );
        }
    }
}
