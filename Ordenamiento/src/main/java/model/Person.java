package model;

public class Person implements Comparable<Person>{
    private String name;
    private int age;
    private String lastname;
    private double altura;

    public Person(String name, int age, String lastname, double  altura) {
        this.name = name;
        this.age = age;
        this.lastname = lastname;
        this.altura = altura;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public int compareTo(Person otherPerson) {
        int result = 0;
        result = this.age - otherPerson.age();

        if(result == 0){
            result = this.name.compareTo(otherPerson.getName());
        }


        return result;
    }
}
