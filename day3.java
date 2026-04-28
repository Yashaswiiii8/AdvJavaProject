
import java.util.*;

public class day3 {

    public static void main(String[] args) {
        ArrayList<String> list=new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("JavaScript");
        Iterator<String> itr=list.iterator();
        System.out.println("The list contains:");
        while (itr.hasNext()) {
            String element=itr.next();
            System.out.println("_"+element);
            if(element.equals("C++")){
                itr.remove();
            }
            
        }
        System.out.println("\nModified list:"+list);

    }
}