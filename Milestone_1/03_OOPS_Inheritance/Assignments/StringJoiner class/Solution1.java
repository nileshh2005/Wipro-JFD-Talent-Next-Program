/* Given an ArrayList containing n names, 
use StringJoiner to construct a new sequence of names separated by
 , (comma) and enclosed in { } brackets. */


import java.util.ArrayList;
import java.util.StringJoiner;

public class solution1 {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();
        names.add("Amit");
        names.add("Rahul");
        names.add("Neha");
        names.add("Priya");

        StringJoiner sj = new StringJoiner(", ", "{", "}");

        names.forEach(sj::add);

        System.out.println(sj);
    }
}