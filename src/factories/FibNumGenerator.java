package factories;

import products.*;

public class FibNumGenerator extends TokenSequenceGenerator {

    public FibNumGenerator() {
        this.product = new NumberTokenSequence();

        this.product.add(0);
        this.product.add(1);
        this.product.add(1);
        this.product.add(2);
        this.product.add(3);
        this.product.add(5);
        this.product.add(8);
        this.product.add(13);
        this.product.add(21);
        this.product.add(34);
    }

    @Override
    public TokenSequence generatorTokenSequence() {
        return this.product;
    }
}
