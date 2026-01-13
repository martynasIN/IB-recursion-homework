package com.ia;

public class SyHi {
    public static int countHi(String str) {
        // No eltters fo sy hi
        if (str.length() < 2) {
            return 0;
        }

        // check first chars for hi
        if (str.substring(0, 2).equals("hi")) {
            return 1 + countHi(str.substring(2)); //escape hi
        } else {
            return countHi(str.substring(1)); // going forwad char by char
        }
    }

    public static void main(String[] args) {
        System.out.println(countHi("xxhixx"));   // 1
        System.out.println(countHi("xhixhix"));  // 2
        System.out.println(countHi("hi"));       // 1
    }
}
