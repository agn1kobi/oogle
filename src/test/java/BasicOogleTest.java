class BasicOogleTest extends SearchEngineContract {

    @Override
    SearchEngine newEngine() {
        return new BasicOogle();
    }

    @Override
    boolean isFast() {
        return false;
    }
}
