package many.com.one.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class MyConfiguration {
    
    @Bean
    public PasswordEncoder passwordEncoder(){
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder pe){

        UserDetails u1 = User.withUsername("gowtham")
                               .password("gowtham123")
                               .roles("ADMIN")
                               .build();
        UserDetails u2 = User.withUsername("nithin")
                               .password("nithin123")
                               .roles("ADMIN,USER")
                               .build();
        UserDetails u3 = User.withUsername("gokul")
                             .password("gokul123")
                             .roles("USER")
                             .build();
        return new InMemoryUserDetailsManager(u1,u2,u3);
    }

    @Bean
    public AuthenticationProvider authpro(UserDetailsService uds,PasswordEncoder pe){
        DaoAuthenticationProvider dao = new DaoAuthenticationProvider(uds);
        dao.setPasswordEncoder(pe);
        return dao;
    }
}
