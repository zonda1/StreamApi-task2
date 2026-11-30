import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Main2 {
    static void main() {
        List<String> names = Arrays.asList("Jack", "Connor", "Harry", "George", "Samuel", "John");
        List<String> families = Arrays.asList("Evans", "Young", "Harris", "Wilson", "Davies", "Adamson", "Brown");
        Collection<Person> persons = new ArrayList<>();
//        for (int i = 0; i < 10_000_000; i++) {
        for (int i = 0; i < 50; i++) {
            persons.add(new Person(
                    names.get(new Random().nextInt(names.size())),
                    families.get(new Random().nextInt(families.size())),
                    new Random().nextInt(100),
                    Sex.values()[new Random().nextInt(Sex.values().length)],
                    Education.values()[new Random().nextInt(Education.values().length)])
            );
        }
        System.out.println(persons);
        Stream<Person> stream = persons.stream();
        Supplier<Stream<Person>> supplier = () -> persons.stream();
        long underEighteanCount = supplier.get().filter(p -> p.getAge() < 18).count();
        System.out.println(underEighteanCount);

        Function<Person, String> personName = Person::getName;
        List<String> namesForArmy = supplier.get().filter(p -> p.getAge() >= 18 && p.getAge() <= 27).map(personName).toList();
        ;
        System.out.println(namesForArmy);

        Comparator<Person> comparator = Comparator.comparing(obj -> obj.getFamily());
        List<Person> ableToWork = supplier.get().filter(p -> p.getEducation() == Education.HIGHER && p.getAge() >= 18).filter(p -> (p.getSex() == Sex.WOMAN && p.getAge() <= 60) || (p.getSex() == Sex.MAN && p.getAge() <= 65)).sorted(comparator).toList();
        System.out.println(ableToWork);
    }
}

enum Sex {
    MAN,
    WOMAN
}

enum Education {
    ELEMENTARY,
    SECONDARY,
    FURTHER,
    HIGHER
}

class Person {
    private String name;
    private String family;
    private Integer age;
    private Sex sex;
    private Education education;

    public Person(String name, String family, int age, Sex sex, Education education) {
        this.name = name;
        this.family = family;
        this.age = age;
        this.sex = sex;
        this.education = education;
    }

    public String getName() {
        return name;
    }

    public String getFamily() {
        return family;
    }

    public Integer getAge() {
        return age;
    }

    public Sex getSex() {
        return sex;
    }

    public Education getEducation() {
        return education;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", family='" + family + '\'' +
                ", age=" + age +
                ", sex=" + sex +
                ", education=" + education +
                '}';
    }
}