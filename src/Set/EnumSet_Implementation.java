package Set;

import java.util.EnumSet;
import java.util.Set;
import java.util.TreeSet;

public class EnumSet_Implementation {

    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY
    }

    public static void main(String[] args) {

        // EnumSet: Specialized, ultra-fast set exclusively for enum types
        Set<Day> enumSet = EnumSet.of(Day.FRIDAY, Day.MONDAY, Day.WEDNESDAY);
        System.out.println("EnumSet (Enum order):      " + enumSet);
    }
}
