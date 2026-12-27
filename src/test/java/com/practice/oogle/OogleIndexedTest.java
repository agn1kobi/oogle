package com.practice.oogle;

class OogleIndexedTest extends OogleContractTest {

    @Override
    protected Oogle createOogle() {
        return new OogleIndexed();
    }
}
