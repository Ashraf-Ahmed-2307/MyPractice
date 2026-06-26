package com.java.basics;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PredefinedInterface {
	public static void main(String[] args) {
		Predicate<Integer> p=i -> i%2 == 0;
		System.out.println(p.test(45));
		System.out.println(p.test(89));
		System.out.println(p.test(90));
		
		String[] names = {"bahubali", " devasena","balla","katta"};
		for(String str:names) {
			Predicate<String> p1 = s->s.length()>5;
			if(p1.test(str)) {
				System.out.println(str);
			}
		}
		Function<Integer,Integer> f = k->k*k;
		System.out.println(f.apply(2));
		System.out.println(f.apply(4));
		System.out.println(f.apply(8));
		
		Function<String , Integer> f1 = st->st.length();
		System.out.println(f1.apply("bahubali"));
		System.out.println(f1.apply("wrongturn"));
		System.out.println(f1.apply("deathtrace"));
		
		Function<String, String> f2 = wrd -> wrd.toUpperCase();
		System.out.println(f2.apply("Sleeping"));
		System.out.println(f2.apply("chatting"));
		System.out.println(f2.apply("last"));
		System.out.println(f2.apply("benches"));
		
		Consumer<String> c = l -> System.out.println(l);
		c.accept("Chatting");
		c.accept("Watching movies");
		c.accept("last 4 benches");
		
		//Supplier<Date> d = ()-> new Date();
		//System.out.println(d.get());
		
		Supplier<String> st = () -> {
			String otp = "";
			for(int i=0; i<6; i++) {
				otp = otp+(int)(Math.random()*10);
			}
			return otp;
		};
		System.out.println(st.get());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
