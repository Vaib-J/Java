import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class JavaCollectionFramWork {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        
        names.add("Vaibhav");
        names.add("Kunal");
        names.add("Aman");
        names.add("Kunal"); // duplicate allowed

        System.out.println("List : " + names);
        System.out.println("Elements at index 1: " + names.get(1));

        names.set(1, "Priya");
        System.out.println("Get: "+ names.get(2));
        System.out.println("Size : " + names.size());
        names.sort(null);
        List<String> copy = List.copyOf(names);
        System.out.println(copy);
        for(String name : names) {
            System.out.println("Names :" + name);
        }

        Iterator<String> it = names.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
        ListIterator<String> it2 = names.listIterator();
        while (it.hasNext()) System.out.println(it.next());
        while (it2.hasPrevious()) {
            System.out.println(it2.previous());
        }
        
        List<Integer> no = new ArrayList<>(List.of(1,4,5,6,7));
        no.add(5);
        no.add(6);
        no.add(5);
        System.out.println(no);

        Integer[] No = no.toArray(new Integer[0]);

        no.stream().sorted().forEach(System.out::println);
    }
}