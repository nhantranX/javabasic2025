package Kieudulieu;

public class Bank {
    static int VAT=1000;
    static float INTEREST_RATE=7.3F;
    static String ADDRESS="HCM";
    static String Bankname="VCB";
    static String phone="03xxx";
public static void getBankinfo()
{
    System.out.println("Bank name: " + Bankname);
    System.out.println("ADDRESS: " + ADDRESS);
    System.out.println("Phone: " + phone);
}
public static float getINTERESTRATE()
{
    return INTEREST_RATE;
}

    public static void main(String[] args) {

    }

}
