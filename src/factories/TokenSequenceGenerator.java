package factories;

import products.TokenSequence;

public abstract class TokenSequenceGenerator<T> {

    protected TokenSequence<T> product;

    public abstract TokenSequence<T> generatorTokenSequence();
}
