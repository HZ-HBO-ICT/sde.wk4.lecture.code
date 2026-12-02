import java.util.ArrayList;
import java.util.Iterator;

public class TokenSequence<T> implements Iterable<T> {
    @Override
    public Iterator<T> iterator() {
        return this._tokens.iterator();
    }

    private ArrayList<T> _tokens;


    public TokenSequence() {
        this._tokens = new ArrayList<>();
    }

    public void add(T token) {
        _tokens.add(token);
    }
}
