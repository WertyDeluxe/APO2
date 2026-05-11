package model;

import java.util.Comparator;

public class ComparadorAltura implements Comparator<Person>{

    @Override
    public int compare(Person p1, Person p2) {
        return (int) (p1.getAltura() - p2.getAltura());
    }
}
