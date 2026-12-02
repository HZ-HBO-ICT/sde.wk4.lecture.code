import java.util.ArrayList;
import java.util.Iterator;

public class TokenSequence<T> {

    private ArrayList<T> _tokens;
    private Iterator<T> _iterator;


    public TokenSequence() {
        this._tokens = new ArrayList<>();
    }

    public T next() {
        if(this._iterator.hasNext())
            return this._iterator.next();

        return null;
    }

    public void add(T token) {
        this._tokens.add(token);

        // avoid concurrency problem (reading while adding)
        // enforce that new iterator is generated after adding
        this._iterator =  this._tokens.iterator();
    }
}
