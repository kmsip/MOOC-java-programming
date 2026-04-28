
import java.util.ArrayList;

public class Room {

    private ArrayList<Person> people;

    public Room() {
        this.people = new ArrayList<>();
    }

    public void add(Person person) {
        people.add(person);
    }

    public boolean isEmpty() {
        if (people.isEmpty()) {
            return true;
        }
        return false;
    }

    public ArrayList<Person> getPersons() {
        return people;
    }
    
    public Person shortest(){
        if (people.isEmpty()){
            return null;
        }
        
        Person returnObject = this.people.get(0);
        
        for (Person person : people){
            if (returnObject.getHeight() > person.getHeight()){
                returnObject = person;
            }
        }
        return returnObject;
    }
    
    public Person take(){
        if (people.isEmpty()){
            return null;
        }
        Person shortest = shortest();
        people.remove(shortest());
        return shortest;
             
    }

}
