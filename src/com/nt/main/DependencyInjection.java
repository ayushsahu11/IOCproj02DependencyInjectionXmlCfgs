package com.nt.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.WishMessageGenerator;

public class DependencyInjection {
	public static void main(String[] args) {
		System.out.println("DependencyInjection.main()(Start)");
		//FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/com/nt/cfgs/applicationcontext.xml");

		//ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/nt/cfgs/applicationcontext.xml");
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationcontext.xml");
		Object obj = ctx.getBean("wmg");
		
		WishMessageGenerator generator = (WishMessageGenerator) obj;
		
		String result = generator.generateWishMessage("Ayush");
		
		System.out.println(result);
		
		ctx.close();
		System.out.println("DependencyInjection.main()(End)");
	}
}
