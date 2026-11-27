package hr.tvz.java.vjezbaZaKolokvij.ispit05;

import java.util.ArrayList;
import java.util.List;

import static hr.tvz.java.vjezbaZaKolokvij.ispit05.Par.najveci;

public class glavna {
   public static void main(String[] args) {

       System.out.println(najveci(List.of(3, 9, 2)));              // 9
       System.out.println(najveci(List.of("ana", "iva", "marko"))); // marko
       try {
           najveci(new ArrayList<Integer>());
       } catch (IllegalArgumentException e) {
           System.out.println(e.getMessage());
       }


    }
}
