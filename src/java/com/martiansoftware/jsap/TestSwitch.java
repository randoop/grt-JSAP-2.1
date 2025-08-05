/*
 * Copyright (c) 2002-2004, Martian Software, Inc.
 * This file is made available under the LGPL as described in the accompanying
 * LICENSE.TXT file.
 */

package com.martiansoftware.jsap;

import org.checkerframework.dataflow.qual.Impure;
import java.util.List;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Tests the Switch class.
 * @author <a href="http://www.martiansoftware.com/contact.html">Marty Lamb</a>
 */
public class TestSwitch extends TestCase {

    /**
     * Creates a new test case with the specified name.
     * @param name the name for this test case.
     */
    @Impure
    public TestSwitch(String name) {
        super(name);
    }

    /**
     * Returns a suite of tests defined by this class
     * @return a suite of tests defined by this class
     */
    @Impure
    public static Test suite() {
        return (new TestSuite(TestSwitch.class));
    }

    /**
     * Tests the ability to retrieve the Switch's ID.
     */
    @Impure
    public void testID() {
        Switch mySwitch = new Switch("mySwitch");
        assertEquals("mySwitch", mySwitch.getID());
    }

    /**
     * Tests the ability to set/get the Switch's short flag.
     */
    @Impure
    public void testShortFlag() {
        Switch mySwitch = new Switch("mySwitch");
        mySwitch.setShortFlag('c');
        assertEquals('c', mySwitch.getShortFlag());
        assertEquals(new Character('c'), mySwitch.getShortFlagCharacter());
    }

    /**
     * Tests the ability to set/get the Switch's long flag.
     */
    @Impure
    public void testLongFlag() {
        Switch mySwitch = new Switch("mySwitch");
        mySwitch.setLongFlag("thisIsMyLongFlag");
        assertEquals("thisIsMyLongFlag", mySwitch.getLongFlag());
    }

    /**
     * Utility method to ensure that the specified List contains a single,
     * true boolean.
     * @param a the List to test.
     */
    @Impure
    private void ensureTrueList(List a) {
        assertNotNull(a);
        assertEquals(1, a.size());
        assertEquals(a.get(0), new Boolean(true));
    }

    /**
     * Utility method to ensure that the specified List contains a single,
     * false boolean.
     * @param a the List to test.
     */
    @Impure
    private void ensureFalseList(List a) {
        assertNotNull(a);
        assertEquals(1, a.size());
        assertEquals(a.get(0), new Boolean(false));
    }

    /**
     * Tests the parsing ability of the Switch.
     */
    @Impure
    public void testSwitchParse() {
        try {
            Switch mySwitch = new Switch("mySwitch");
            ensureTrueList(mySwitch.parse(null));
            ensureTrueList(mySwitch.parse("true"));
            ensureFalseList(mySwitch.parse("false"));
        } catch (JSAPException e) {
            fail(e.getMessage());
        }

    }
}
