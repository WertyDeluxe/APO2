package ui;

import model.ComparadorAltura;
import model.ComparatorPerson;
import model.Person;
import model.SortingController;

import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        SortingController controller = new SortingController();
        System.out.println(controller.compareIntegers(2, 3));
        System.out.println(controller.compareStrings("Nombre1", "Nombre2"));


        Person p1 = new Person("Name1",10, "LastName1", 170);
        Person p2 = new Person("Name2",10, "LastName2", 160);

        System.out.println(controller.comparePersons(p1, p2));

        Comparator<Person> comparatorLastName = new ComparatorPerson();
        System.out.println(controller.comparePersons(p1, p2, comparatorLastName));

        Comparator<Person> comparadorAltura = new ComparadorAltura();
        System.out.println(controller.comparePersons(p1, p2, comparadorAltura));

        Comparator<Person> personCom2 = (p1, p2){
            @Override
            public int compare(Person p1, Person p2){
                return 0;
            }
        }

        Comparator<Person> personCom = (p1, p2) -> {
            return p1.getAge() - p2.getAge();
        };

        System.out.println(controller.comparePersons(p1, p2, personCom2));

        //Collections.sort();
        //Arrays.sort();
    }
}
