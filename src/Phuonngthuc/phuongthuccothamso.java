package Phuonngthuc;

public class phuongthuccothamso {
    static float INTERES_RATE = 7.3F;

    public static double tinhlai(long sotiengui) {
        return ((sotiengui * INTERES_RATE) / 100);

    }

    public static int cong2songuyen(int number1, int nummber2) {
        return number1 + nummber2;
    }

    public static void main(String[] args) {
        System.out.println(tinhlai(500000666660));
        System.out.println("Cong 2 so nguyen: " + cong2songuyen(100, 200));
    }
}
