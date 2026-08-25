package libs.gameLogic;

public final class Dice {
    private int outcome;
    private final RandomEngine randomEngine;
    private final int lowerBound;
    private final int upperBound;

    public Dice(int numberOfFaces, int lowerBound, RandomEngine randomEngine){
        this(randomEngine, lowerBound ,numberOfFaces);
    }

    public Dice(RandomEngine randomEngine, int numberOfFaces){
        this(randomEngine, 1 ,numberOfFaces);
    }

    public Dice(RandomEngine randomEngine){
        this(randomEngine, 1, 6);
    }

    private Dice(RandomEngine randomEngine, int lowerBound, int upperBound){
        if (upperBound <= 0){
            throw new IllegalArgumentException("upperBound не может быть меньше нуля");
        }
        if (randomEngine == null) {
            throw new IllegalArgumentException("randomEngine не может быть null");
        }
        if (lowerBound > upperBound){
            throw new IllegalArgumentException("upperBound не может быть меньше lowerBound");
        }
        if (lowerBound <= 0){
            throw new IllegalArgumentException("lowerBound не может быть меньше нуля");
        }
        this.lowerBound = lowerBound;
        this.randomEngine = randomEngine;
        this.upperBound = upperBound;
    }

    public int getOutcome() {
        return outcome;
    }

    public int roll(){
        this.outcome = randomEngine.getRandomNumber(lowerBound, upperBound);
        return outcome;
    }
}