/*
 * Copyright (c) 2002-2004, Martian Software, Inc.
 * This file is made available under the LGPL as described in the accompanying
 * LICENSE.TXT file.
 */
package com.martiansoftware.jsap.xml;

import org.checkerframework.dataflow.qual.Impure;
import org.checkerframework.dataflow.qual.Pure;
import com.martiansoftware.jsap.JSAP;

/**
 * Provides support for loading JSAP configurations at runtime
 * via an xml file.  You don't need to access this class directly;
 * instead, use JSAP's constructors that support xml.
 * 
 * @author <a href="http://www.martiansoftware.com/contact.html">Marty Lamb</a>
 */
abstract class FlaggedConfig extends ParameterConfig {
	
	private char shortFlag = JSAP.NO_SHORTFLAG;
	private String longFlag = JSAP.NO_LONGFLAG;
	
	@Pure
	public String getLongFlag() {
		return longFlag;
	}
	
	@Impure
	public void setLongFlag(String longFlag) {
		this.longFlag = longFlag;
	}

	@Pure
	public char getShortFlag() {
		return shortFlag;
	}

	@Impure
	public void setShortFlag(char shortFlag) {
		this.shortFlag = shortFlag;
	}

	@Impure
	protected void configure(com.martiansoftware.jsap.FlaggedOption option) {
		super.configure(option);
	}
}
