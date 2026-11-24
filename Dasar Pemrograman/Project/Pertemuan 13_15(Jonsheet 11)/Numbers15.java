public class Numbers15 {
    public static void main(String[] args) {
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        int[][] salinanBenar = new int[myNumbers.length][];
        for (int i = 0; i < myNumbers.length; i++) {
            salinanBenar[i] = myNumbers[i].clone();
        }
        salinanBenar[0][0] = 99;
        System.out.println(myNumbers[0][0]);

        int[][] salinanLangsung = myNumbers.clone();
        salinanLangsung[0][0] = 77;
        System.out.println(myNumbers[0][0]);
    }
}