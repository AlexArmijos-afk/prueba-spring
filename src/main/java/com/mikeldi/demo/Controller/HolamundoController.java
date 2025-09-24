package com.mikeldi.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/mikeldi")
public class HolamundoController {
	@GetMapping("/holamundo")
	public String holamundo() {
		return "holaMundo";
	}
	
}
