package com.example.listaludzi;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import jakarta.annotation.PostConstruct;
import java.util.List;

@Service
public class PersonService{
    private List<Person> people=new ArrayList<>();

    @PostConstruct
    public void init(){
        people.add(new Person("Lewis", "Hamilton"));
        people.add(new Person("Kimi", "Raikkonen"));
    }

    public List<Person> getPeople(){
        return people;
    }

    public Person getPerson(int index){
        return people.get(index);
    }

    public void addPerson(Person person){
        people.add(person);
    }

    public void setPerson(int index, Person person){
        people.set(index, person);
    }

    public void removePerson(int index){
        people.remove(index);
    }
}