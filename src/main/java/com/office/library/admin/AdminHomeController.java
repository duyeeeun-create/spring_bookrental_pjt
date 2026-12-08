package com.office.library.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin") //공통적인걸 클래스 위에 mapping
public class AdminHomeController {
	
	@RequestMapping({"", "/"} ) //경우의 수 ({"/admin", "/admin/"} )
	public String home() {
		
		System.out.println("[AdminHomeController] home()");
		
		String nextPage = "admin/home";
		
		return nextPage;
	}
	

}
