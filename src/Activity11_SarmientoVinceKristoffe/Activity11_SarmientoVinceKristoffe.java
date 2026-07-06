package Activity11_SarmientoVinceKristoffe;

public class Activity11_SarmientoVinceKristoffe {
    public static void main(String[] args) {

        int[] lottoNumbers = new int[6];
        int count = 0;

        System.out.println("Lotto Simulator");
        System.out.println("====================");

        while (count < 6) {

            int randomNumber = (int) (Math.random() * 58) + 1;
            boolean duplicate = false;

            for (int i = 0; i < count; i++) {
                if (lottoNumbers[i] == randomNumber) {
                    duplicate = true;
                }
            }

            if (duplicate == false) {
                lottoNumbers[count] = randomNumber;
                count++;
            }
        }

        for (int i = 0; i < 6; i++) {
            System.out.println(lottoNumbers[i]);
        }
    }
    
}
