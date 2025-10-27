package org.example;

public class CheckCode {

    /*
    Checked Exception ve Unchecked Exception
     */

    public static void main(String[] args) {
        try {
            xetaAtanMethod();
        } catch (Exception ex) {
            System.out.println("men tutdum");
        }
    }


    public static void xetaAtanMethod() throws Exception{ //uzerimden atiram
        throw new InterruptedException("hansisa bir problem bash verdi"); //checked
    }





//    public static void main(String[] args) {
//        try {
//            checkAge(19);
//        } catch (IllegalArgumentException iae) { //xeta tutulur
//            System.out.println(iae.getMessage());
//        }
//    }
//
//
//    public static void checkAge(int age) {
//        if(age < 18) {
//            throw new IllegalArgumentException("yashiniz 18 den kichikdir"); //xeta atilir
//        } else {
//            System.out.println("accessiniz qebul edildi");
//        }
//    }


}
