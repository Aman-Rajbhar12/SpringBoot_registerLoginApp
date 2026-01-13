package RegiLoginApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import RegiLoginApp.entities.User;
import RegiLoginApp.service.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class Mycontroller {
	
	@Autowired
	private UserServiceImpl userServiceImpl;

	@GetMapping("/regPage")
	public String openRegPage(Model model) {
		model.addAttribute("user", new User());
		return  "Register";
	}
	
	@PostMapping("/regForm")
	public String submitRegForm(@ModelAttribute User user, Model model){
		boolean status = userServiceImpl.registerUser(user);
		if (status) {
			model.addAttribute("SuccessMsg", "User Registerd Successfully");
		} else {
			model.addAttribute("errorMsg", "User not Registerd due to some error");
		}
		return "Register";
	}
	
	@GetMapping("/loginPage")
	public String openLoginPage(Model model) {
		model.addAttribute("user", new User());
		return "Login";
	}
	
	@PostMapping("/loginForm")
	public String SubmitLoginPage(@ModelAttribute User user ,Model model) {
	  User validUser = userServiceImpl.loginUser(user.getEmail(), user.getPassword());
		
		if (validUser != null) {
			model.addAttribute("modelName", validUser.getName());
			return "profile";
		} 
		else 
		{
			model.addAttribute("errorMsg","Email Id and Password din`t matched");	
			return "Login";
		}
	
	}
	
	@GetMapping("/logout")
	public String logout(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if(session !=null) {
			session.invalidate();
		}
		return "redirect:/loginPage";
		
	}
	
}
