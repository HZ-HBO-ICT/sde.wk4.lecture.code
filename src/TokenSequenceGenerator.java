public abstract class TokenSequenceGenerator {

    protected TokenSequence product;

    public TokenSequenceGenerator() {
        this.product = new TokenSequence();
    }

    public abstract TokenSequence generatorTokenSequence();
}
