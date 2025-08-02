package Lab1;

public class Swapping {

    public static void main(String[] args) {
        int Tombag = 3;
        int Jerrybag = 5;

        System.out.println("Before Swapping:");
        System.out.println("Tom contains no.of bags : " + Tombag);
        System.out.println("Jerry contains no.of bags : " + Jerrybag);

        // correct swap using temp to hold original Tombag
        int temp = Tombag;
        Tombag = Jerrybag;
        Jerrybag = temp;

        System.out.println("After Swapping:");
        System.out.println("Tom contains no.of bags : " + Tombag);
        System.out.println("Jerry contains no.of bags : " + Jerrybag);
    }
}
