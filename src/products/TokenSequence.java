package products;

import java.util.ArrayList;
import java.util.Iterator;

public abstract class TokenSequence<T> {

    protected ArrayList<T> _tokens;
    private Iterator<T> _iterator;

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
