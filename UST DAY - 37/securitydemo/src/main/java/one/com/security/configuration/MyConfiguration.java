package one.com.security.configuration;

import java.util.ArrayList;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
@EnableMethodSecurity
public class MyConfiguration {
    @Bean
    public PasswordEncoder passwordEncoder(){
        return NoOpPasswordEncoder.getInstance(); 
    }
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder pe){
        User u1 = new User("nithin","nithin@123",new ArrayList<>());
        User u2 = new User("gokul","itsmetrans",new ArrayList<>());
        return new InMemoryUserDetailsManager(u1,u2);
    }
    @Bean
    public AuthenticationProvider authenticationProvider(PasswordEncoder pe, UserDetailsService uds){
        DaoAuthenticationProvider dao = new DaoAuthenticationProvider(uds);
        dao.setPasswordEncoder(pe);
        return dao;
    }
}
