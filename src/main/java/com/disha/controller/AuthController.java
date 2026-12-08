package com.disha.controller;
import com.disha.model.User; import com.disha.repository.UserRepository;
import jakarta.servlet.http.HttpSession; import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*;
@Controller
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder;
 public AuthController(UserRepository u,PasswordEncoder e){users=u;encoder=e;}
 @GetMapping({"/","/login"}) public String login(){return "login";}
 @GetMapping("/register") public String register(){return "register";}
 @PostMapping("/register") public String create(@RequestParam String name,@RequestParam String email,@RequestParam String password,Model model){
  if(users.existsByEmail(email)){model.addAttribute("error","An account with this email already exists.");return "register";}
  if(password.length()<8){model.addAttribute("error","Password must contain at least 8 characters.");return "register";}
  User u=new User(name,email,encoder.encode(password)); users.save(u); return "redirect:/login?registered";
 }
 @PostMapping("/login") public String authenticate(@RequestParam String email,@RequestParam String password,HttpSession session,Model model){
  User u=users.findByEmail(email).orElse(null);
  if(u==null||!encoder.matches(password,u.getPassword())){model.addAttribute("error","Invalid email or password.");return "login";}
  session.setAttribute("userId",u.getId()); return "redirect:/dashboard";
 }
 @GetMapping("/logout") public String logout(HttpSession session){session.invalidate();return "redirect:/login";}
}
