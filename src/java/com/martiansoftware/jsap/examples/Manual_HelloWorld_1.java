package com.martiansoftware.jsap.examples;
import org.checkerframework.dataflow.qual.Impure;

// @@snip:Manual_HelloWorld_1@@
public class Manual_HelloWorld_1 {

	@Impure
	public static void main(String[] args){
		System.out.println("Hello, World!");
	}
}
// @@endSnip@@