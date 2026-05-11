package model;

import java.util.Comparator;

public class ComparatorPerson implements Comparator<Person>{

    @Override
    public int compare(Person p1, Person p2) {
        return p1.getLastname().compareTo(p2.getLastname());
    }

}
