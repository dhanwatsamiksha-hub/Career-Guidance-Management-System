package com.disha.controller;
import com.disha.model.User; import com.disha.repository.UserRepository; import com.disha.repository.CareerRepository;
import jakarta.servlet.http.HttpSession; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*;
@Controller
public class DashboardController {
 private final UserRepository users; private final CareerRepository careers;
 public DashboardController(UserRepository u,CareerRepository c){users=u;careers=c;}
 private User current(HttpSession s){Object id=s.getAttribute("userId");return id==null?null:users.findById((Long)id).orElse(null);}
 @GetMapping("/dashboard") public String dashboard(HttpSession s,Model m){User u=current(s);if(u==null)return "redirect:/login";m.addAttribute("user",u);m.addAttribute("careerCount",careers.count());return "dashboard";}
 @GetMapping("/profile") public String profile(HttpSession s,Model m){User u=current(s);if(u==null)return "redirect:/login";m.addAttribute("user",u);return "profile";}
 @PostMapping("/profile") public String update(@RequestParam String name,@RequestParam(required=false) String branch,@RequestParam(required=false) String yearOfStudy,HttpSession s){User u=current(s);if(u==null)return "redirect:/login";u.setName(name);u.setBranch(branch);u.setYearOfStudy(yearOfStudy);users.save(u);return "redirect:/profile?updated";}
 @GetMapping("/careers") public String careers(HttpSession s,Model m){if(current(s)==null)return "redirect:/login";m.addAttribute("careers",careers.findAll());return "careers";}
 @GetMapping("/assessment") public String assessment(HttpSession s){return current(s)==null?"redirect:/login":"assessment";}
 @PostMapping("/assessment") public String result(@RequestParam String interest,HttpSession s,Model m){if(current(s)==null)return "redirect:/login";String suggestion=switch(interest){case "logic"->"Java Developer";case "design"->"Frontend Developer";case "data"->"Data Analyst";case "security"->"Cybersecurity Analyst";default->"Cloud Engineer";};m.addAttribute("suggestion",suggestion);return "result";}
}
