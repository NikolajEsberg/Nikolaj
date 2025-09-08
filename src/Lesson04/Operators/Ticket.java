package Lesson04.Operators;

public class Ticket {
    private int age;
    private boolean hasTicket;

    public Ticket(int age, boolean hasTicket) {
        this.age = age;
        this.hasTicket = hasTicket;
    }
    public String canEnter(){
        if (age >= 18 && hasTicket) {
            return "Welkommen ind!";
        }  else if (age < 18 && hasTicket) {
            return "Du har billet, men du er for ung";
        } else  {
            return "Du kan ikke komme ind";
        }
    }
    public int getAge() {
        return age;
    }
    public boolean getHasTicket() {
        return hasTicket;
    }
}
