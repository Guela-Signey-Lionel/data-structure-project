package structures;

import java.util.Stack;

public class ActivityStack {

    private Stack<String> pile = new Stack<>();

    public void push(String activite) {
        pile.push(activite);
    }

    public String pop() {
        return pile.isEmpty() ? null : pile.pop();
    }

    public void afficher() {
        System.out.println("Activités récentes :");
        for (String act : pile) {
            System.out.println("- " + act);
        }
    }
}

