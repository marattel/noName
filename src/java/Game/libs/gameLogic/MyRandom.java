package libs.gameLogic;

public final class MyRandom implements RandomEngine {

    public MyRandom(){

    }

    @Override
    public int getRandomNumber(int lowerBound, int upperBound) {
        return (int) (Math.random() * (upperBound - lowerBound + 1)) + lowerBound;
    }
}
