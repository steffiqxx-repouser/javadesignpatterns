package com.example.pattern;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class TreeFactoryTest {
    public static void run() {
        factoryReusesTreeTypesWithTheSameAttributes();
        factoryCreatesSeparateTypesForDifferentAttributes();
    }

    private static void factoryReusesTreeTypesWithTheSameAttributes() {
        int initialCount = TreeFactory.getSharedTypeCount();
        TreeType first = TreeFactory.getTreeType(
                "TestReuse", "Blue", "Smooth");
        int afterCreation = TreeFactory.getSharedTypeCount();
        TreeType second = TreeFactory.getTreeType(
                "TestReuse", "Blue", "Smooth");

        TestAssertions.isSame(first, second);
        TestAssertions.assertEquals(initialCount + 1, afterCreation);
        TestAssertions.assertEquals(afterCreation,
                TreeFactory.getSharedTypeCount());
    }

    private static void factoryCreatesSeparateTypesForDifferentAttributes() {
        TreeType oak = TreeFactory.getTreeType(
                "TestDistinct", "Green", "OakTexture");
        TreeType pine = TreeFactory.getTreeType(
                "TestDistinct", "DarkGreen", "PineTexture");

        TestAssertions.isNotSame(oak, pine);
    }
}
