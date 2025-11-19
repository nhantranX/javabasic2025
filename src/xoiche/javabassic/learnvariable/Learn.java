package xoiche.javabassic.learnvariable;

public  class Learn {
    static int b=0;
    int c = 20;
    static Learn abc= new Learn();
    public void sayhello()
    {
        int n= 20;
        System.out.println("Gia tri la: "+ n);
        System.out.println(c);
    }

    public static void main(String[] args) {
        System.out.println(b);

                abc.sayhello();
    }
}