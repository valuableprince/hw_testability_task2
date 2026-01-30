public class BmiService {
    public int calculate(double heightMeters, int weightKilo) {
        int resulBmi = (int) (weightKilo / (heightMeters * heightMeters));
        return resulBmi;
    }
}
