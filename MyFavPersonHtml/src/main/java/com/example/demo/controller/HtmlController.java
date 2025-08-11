package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HtmlController {
	@GetMapping("FavPerson.html")
	public String getPersonInfo()
	{
		return "this is my fav person";
	}
	@GetMapping("2Person.html")
	public String getInfo()
	{
		return "its done";
	}

}
