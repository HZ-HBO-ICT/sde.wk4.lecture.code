package factories;

import products.*;

public class AOneToTenTokenGenerator extends TokenSequenceGenerator {

    public AOneToTenTokenGenerator() {
        this.product = new NumberTokenSequence();

        this.product.add(1);
        this.product.add(2);
        this.product.add(3);
        this.product.add(4);
        this.product.add(5);
        this.product.add(5);
        this.product.add(6);
        this.product.add(7);
        this.product.add(8);
        this.product.add(9);
    }

    @Override
    public TokenSequence generatorTokenSequence() {
        return this.product;
    }
}
