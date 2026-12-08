package com.disha.config;
import com.disha.model.Career; import com.disha.repository.CareerRepository;
import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
@Configuration public class DataInitializer {
 @Bean CommandLineRunner seedCareers(CareerRepository repo){return args->{
  if(repo.count()==0){
   repo.save(new Career("Java Developer","Build backend applications, APIs and enterprise software.","Java, OOP, SQL, Spring Boot","Software Development"));
   repo.save(new Career("Frontend Developer","Create accessible and responsive user interfaces.","HTML, CSS, JavaScript, React","Web Development"));
   repo.save(new Career("Data Analyst","Explore datasets and communicate useful insights.","Python, SQL, Excel, Statistics","Data"));
   repo.save(new Career("Cybersecurity Analyst","Help protect systems, networks and information.","Networking, Linux, Security fundamentals","Security"));
   repo.save(new Career("Cloud Engineer","Deploy and maintain reliable cloud infrastructure.","Linux, Networking, AWS/Azure, Docker","Cloud"));
  }
 };}
}
