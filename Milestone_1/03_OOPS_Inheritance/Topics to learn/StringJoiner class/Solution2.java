/*Given two StringJoiners s1 and s2 which contains n city names separated by - (hyphen), 
display the output for the given cases:  
    i) s1 merged to s2. 
    ii) s2 merged to s1. */



import java.util.StringJoiner;

public class solution2 {
    public static void main(String[] args) {

        StringJoiner s1 = new StringJoiner("-");
        s1.add("Delhi").add("Mumbai").add("Pune");

        StringJoiner s2 = new StringJoiner("-");
        s2.add("Chennai").add("Bangalore").add("Hyderabad");

        // i) s1 merged to s2
        StringJoiner m1 = new StringJoiner("-");
        m1.merge(s1).merge(s2);
        System.out.println("s1 merged to s2: " + m1);

        // ii) s2 merged to s1
        StringJoiner m2 = new StringJoiner("-");
        m2.merge(s2).merge(s1);
        System.out.println("s2 merged to s1: " + m2);
    }
}