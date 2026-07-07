/*Use Optional class and avoid NullPointerException from the below code:  
    String names[ ] = new String[5]; 
    System.out.print(names[0].length( ));*/

    import java.util.Optional;

public class solution1 {
    public static void main(String[] args) {

        String[] names = new String[5];

        Optional<String> name = Optional.ofNullable(names[0]);

        if (name.isPresent()) {
            System.out.println(name.get().length());
        } else {
            System.out.println("Value is null");
        }
    }
}