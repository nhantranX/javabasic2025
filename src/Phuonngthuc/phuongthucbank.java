package Phuonngthuc;

import Kieudulieu.Bank;

public class phuongthucbank {
    public static void main(String[] args) {
        Bank.getBankinfo();
        double tongtienn = (Bank.getINTERESTRATE() * 100000000)/100;
        System.out.println("Tong tien: " + tongtienn);
    }
}
