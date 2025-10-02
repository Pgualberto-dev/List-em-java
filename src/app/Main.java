package app;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> list = new ArrayList<>();

        list.add("Maria");
        list.add("Ana");
        list.add("Pablo");
        list.add("Hanna");// list.add para adicionar um elemento
        list.add(2,"Paola"); // list.add para adicionar um elemento no meio da lista

        System.out.println(list.size());


        for(String s: list){
            System.out.println(s);
        }
        System.out.println("__________________");

        list.removeIf(x -> x.charAt(0) == 'A');//x -> x.charAt(0) == 'a' função lambda chama se predicado me retorna true ou false
        for(String s: list) {
            System.out.println(s);
        }
        System.out.println("___________________");
        System.out.println("Index of bob: " + list.indexOf("Marco"));// list.indexOf econtrar um elemento na lista
        System.out.println("___________________");

        List<String> result = list.stream().filter(x -> x.charAt(0) == 'P').toList(); // o .toList() Retorna uma lista imutavel
        List<String> result1 = list.stream().filter(x -> x.charAt(0) == 'P').collect(Collectors.toList()); //.collect(Collectors.toList()) retorna uma lista multavel

        for(String s: result) {
            System.out.println(s);
        }
        System.out.println("___________________");
        String name = list.stream().filter(x -> x.charAt(0) == 'z').findFirst().orElse(null);//pega o primeiro elemento de acordo com o predicado
        System.out.println(name);

    }
}
