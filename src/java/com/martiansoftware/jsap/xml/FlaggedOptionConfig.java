/*
 * Copyright (c) 2002-2004, Martian Software, Inc.
 * This file is made available under the LGPL as described in the accompanying
 * LICENSE.TXT file.
 */
package com.martiansoftware.jsap.xml;

import org.checkerframework.dataflow.qual.Impure;
import org.checkerframework.dataflow.qual.Pure;
import com.martiansoftware.jsap.FlaggedOption;
import com.martiansoftware.jsap.JSAP;
import com.martiansoftware.jsap.Parameter;

/**
 * Provides support for loading JSAP configurations at runtime
 * via an xml file.  You don't need to access this class directly;
 * instead, use JSAP's constructors that support xml.
 * 
 * @author <a href="http://www.martiansoftware.com/contact.html">Marty Lamb</a>
 */
class FlaggedOptionConfig extends FlaggedConfig {

	private boolean allowMultipleDeclarations = JSAP.NO_MULTIPLEDECLARATIONS;
	private boolean list = JSAP.NOT_LIST;
	private char listSeparator = JSAP.DEFAULT_LISTSEPARATOR;
	private StringParserConfig stringParser = null;
	private boolean required = JSAP.NOT_REQUIRED;
	@Impure
	public FlaggedOptionConfig() {
		super();
	}

	@Pure
	public boolean allowMultipleDeclarations() {
		return allowMultipleDeclarations;
	}

	@Impure
	public void setAllowMultipleDeclarations(boolean allowMultipleDeclarations) {
		this.allowMultipleDeclarations = allowMultipleDeclarations;
	}

	@Pure
	public boolean isList() {
		return list;
	}

	@Impure
	public void setList(boolean list) {
		this.list = list;
	}

	@Pure
	public char getListSeparator() {
		return listSeparator;
	}

	@Impure
	public void setListSeparator(char listSeparator) {
		this.listSeparator = listSeparator;
	}

	@Pure
	public boolean isRequired() {
		return required;
	}

	@Impure
	public void setRequired(boolean required) {
		this.required = required;
	}

	@Pure
	public StringParserConfig getStringParser() {
		return stringParser;
	}

	@Impure
	public void setStringParser(StringParserConfig stringParser) {
		this.stringParser = stringParser;
	}
	
	@Impure
	protected void configure(FlaggedOption option) {
		super.configure(option);
		option.setUsageName(getUsageName());

		option.setShortFlag(getShortFlag());
		option.setLongFlag(getLongFlag());
		option.setAllowMultipleDeclarations(allowMultipleDeclarations());
		option.setListSeparator(getListSeparator());
		option.setList(isList());
		option.setRequired(isRequired());

		if (stringParser != null) {
			option.setStringParser(stringParser.getConfiguredStringParser());
		}
	}
	
	@Impure
	public Parameter getConfiguredParameter() {
		FlaggedOption result = new FlaggedOption(getId());
		configure(result);
		return (result);
	}
}
