// Given a String address, print the address if it is not null or else print the default address as "India".


import java.util.Optional;

public class solution2 {
    public static void main(String[] args) {

        String address = null;

        String result = Optional.ofNullable(address).orElse("India");

        System.out.println(result);
    }
}