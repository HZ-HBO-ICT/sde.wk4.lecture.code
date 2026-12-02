package factories;

import products.*;

public class AlphaBetGenerator extends TokenSequenceGenerator<String> {

    public AlphaBetGenerator() {
        this.product = new StringTokenSequence();

        this.product.add("A");
        this.product.add("B");
        this.product.add("C");
        this.product.add("D");
        this.product.add("E");
        this.product.add("F");
        this.product.add("G");
    }

    @Override
    public TokenSequence generatorTokenSequence()
    {
        return this.product;
    }
}
