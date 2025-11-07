package com.deepanshu.springbootsampleapp;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	@RequestMapping(value="/hello",method = RequestMethod.GET)
	public String hello	()
	{
		return "Hello World";
	}

	@RequestMapping(value = "/hello/{name}", method = RequestMethod.GET)
	public String helloName (@PathVariable("name") String name) {
		return "Hello "+ name;
	}


	@RequestMapping(value = "/hello/{Fname}/{Lname}", method = RequestMethod.GET)
	public String helloName (@PathVariable ("Fname") String Fname , @PathVariable ("Lname") String Lname) {
		return "Hello "+ Fname +" "+ Lname;
	}

}
