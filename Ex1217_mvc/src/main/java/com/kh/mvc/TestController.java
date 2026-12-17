package com.kh.mvc;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import vo.PersonVO;

//@(어노테이션) : 프로그래밍 주석
//특정 클래스나 기능을 상황에 맞게 동작하도록 정의하는 기능
@Controller
public class TestController {
	
	public TestController() {
		System.out.println("---TestController 생성자 호출---");
	}
	
	@RequestMapping("/")
	public String main() {
		return "test_param";
	}
	
	//파라미터 수신1
	//insert.do?name=홍길동&age=30&tel=010-111
	@RequestMapping("/insert1.do")
	public String insert1( Model model, @RequestParam("name") String name1, int age, String tel ) {
		
		PersonVO vo = new PersonVO();
		vo.setName(name1);
		vo.setAge(age);
		vo.setTel(tel);
		model.addAttribute("vo", vo);
		
//		model.addAttribute("name", name1);
//		model.addAttribute("age", age);
//		model.addAttribute("tel", tel);
		
		return "param_res";
		
	}
	
	//파라미터 수신2
	//insert2.do?name=홍길동&age=20&tel=010...
	@RequestMapping("/insert2.do")
	public String insert2( Model model, PersonVO vo ) {
		
		model.addAttribute("vo", vo);
		return "param_res";
		
	}
	
	@RequestMapping("/test.do")
	public String test() {
		System.out.println("test.do 매핑 호출");
		//포워딩
		return "test";
	}
	
	@RequestMapping("/greet.do")
	public String greet( Model model, HttpServletRequest request ) {
		
		model.addAttribute("msg", "바인딩 된 값");
		
		String[] msg2 = {"안녕", "hi", "hello"};
		model.addAttribute("msg2", msg2);
		
		String ip = request.getRemoteAddr();
		model.addAttribute("ip", ip);
		
		return "greet";
		
	}

}
