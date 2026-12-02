import factories.AlphaBetGenerator;
import factories.FibNumGenerator;
import factories.TokenSequenceGenerator;
import products.TokenSequence;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        TokenSequenceGenerator factory = new AlphaBetGenerator();

        TokenSequence tokens = factory.generatorTokenSequence();

        for(int i = 0; i < 10; i++) {
            Object token = tokens.next();

            System.out.println(token);
        }
    }
}