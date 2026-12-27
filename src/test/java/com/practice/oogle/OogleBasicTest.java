package com.practice.oogle;

class OogleBasicTest extends OogleContractTest {

    @Override
    protected Oogle createOogle() {
        return new OogleBasic();
    }
}
