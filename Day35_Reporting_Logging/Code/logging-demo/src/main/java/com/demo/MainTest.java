package com.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MainTest {

    private static final Logger log =
            LoggerFactory.getLogger(MainTest.class);

    public static void main(String[] args) {

        log.info("Application Started");
        log.warn("This is warning");
        log.error("This is error");

    }
}