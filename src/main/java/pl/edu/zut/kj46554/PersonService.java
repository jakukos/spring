package pl.edu.zut.kj46554;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {
    private List<Person> peopleData;

    @PostConstruct
    public void init(){
        peopleData = new ArrayList<>();
        peopleData.add(new Person("Andrzej", "Nowak"));
        peopleData.add(new Person("Jan", "Kowalski"));
    }

    public void addPerson(Person person) {
        peopleData.add(person);
    }

    public void removePerson(int id) {
        peopleData.remove(id);
    }

    // Gettery
    public List<Person> getPeople() {
        return peopleData;
    }

    public Person getPerson(int id) {
        return peopleData.get(id);
    }

    // Settery
    public void setPerson(int id, Person person) {
        peopleData.set(id, person);
    }

}
