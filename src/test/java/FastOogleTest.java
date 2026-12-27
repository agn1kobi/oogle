class FastOogleTest extends SearchEngineContract {

    @Override
    SearchEngine newEngine() {
        return new FastOogle();
    }

    @Override
    boolean isFast() {
        return true;
    }
}
