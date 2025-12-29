package com.excelr.ExcelrAugOauthDemo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.excelr.ExcelrAugOauthDemo.util.JwtFilter;

@EnableWebSecurity
@Configuration
public class MyWebSecurity {

	    @Autowired
	    private UserDetailsServiceImpl userDetailsService;

	    @Autowired
	    private JwtFilter jwtFilter;
	    
	    @Autowired
	    private PasswordEncoder passwordEncoder;
	    
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		
		http
        .authorizeHttpRequests()
            .requestMatchers("/welcome").hasAnyRole("USER", "ADMIN")
            .requestMatchers("/greet").hasRole("ADMIN")
            .anyRequest().permitAll();
		http.sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

		 http.authenticationProvider(myAuthenticationProvider());

		return http.build();
	}
	

	@Bean
	public AuthenticationProvider myAuthenticationProvider() {
		DaoAuthenticationProvider daoProvider=new DaoAuthenticationProvider();
		daoProvider.setUserDetailsService(userDetailsService);
		daoProvider.setPasswordEncoder(passwordEncoder);
		return daoProvider;
	}



}

