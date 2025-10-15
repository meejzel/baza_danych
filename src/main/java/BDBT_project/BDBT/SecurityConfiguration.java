package BDBT_project.BDBT;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import
        org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration
@EnableWebSecurity
public class SecurityConfiguration extends WebSecurityConfigurerAdapter {


    @Autowired
    private UserLoginService userDetailsService;



    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.inMemoryAuthentication()
                .withUser("admin")
                .password("admin")
                .roles("ADMIN");
        auth.userDetailsService(userDetailsService)
                .passwordEncoder(NoOpPasswordEncoder.getInstance());


    }


    @Bean
    public PasswordEncoder getPasswordEncoder() { return NoOpPasswordEncoder.getInstance();
    }
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .authorizeRequests()
                .antMatchers("/", "/index").permitAll()
                //.antMatchers("/resources/static/**").permitAll()
                .antMatchers("/main").authenticated()
                .antMatchers("/adresy").authenticated()
                .antMatchers("/newAdresy").authenticated()
                .antMatchers("/editAdresy/").authenticated()

                .antMatchers("/liczniki").authenticated()
                .antMatchers("/newLiczniki").authenticated()
                .antMatchers("/editLiczniki/**").authenticated()
                .antMatchers("/editLiczniki").authenticated()

                .antMatchers("/pracownicy").authenticated()
                .antMatchers("/newPracownicy").authenticated()
                .antMatchers("/editPracownicy/**").authenticated()
                .antMatchers("/editPracownicy/").authenticated()
                .antMatchers("/umowy").authenticated()
                .antMatchers("/newUmowy").authenticated()
                .antMatchers("/editUmowy/**").authenticated()
                .antMatchers("/editUmowy/").authenticated()

                .antMatchers("/klienci").authenticated()
                .antMatchers("/newKlienci").authenticated()
                .antMatchers("/editKlienci").authenticated()
                .antMatchers("/editKlienci/**").authenticated()
                .antMatchers("/editKlientUser/**").authenticated()

                .antMatchers("/umowyUser").authenticated()
                .antMatchers("/licznikiUser").authenticated()
                .antMatchers("umowyUser/**").authenticated()
                .antMatchers("licznikiUser/**").authenticated()

                .antMatchers("/main_admin").access("hasRole('ADMIN')")
                .antMatchers("/klienci").access("hasRole('ADMIN')")
                .antMatchers("/editklienci").access("hasRole('ADMIN')")
                .antMatchers("/editklienci/**").access("hasRole('ADMIN')")
                .antMatchers("/newklienci").access("hasRole('ADMIN')")
                .antMatchers("/liczniki").access("hasRole('ADMIN')")
                .antMatchers("/newLiczniki").access("hasRole('ADMIN')")
                .antMatchers("/editLiczniki/").access("hasRole('ADMIN')")
                .antMatchers("/editLiczniki/**").access("hasRole('ADMIN')")
                .antMatchers("/editLiczniki").access("hasRole('ADMIN')")

                .antMatchers("/pracownicy").access("hasRole('ADMIN')")
                .antMatchers("/editPracownicy/").access("hasRole('ADMIN')")
                .antMatchers("/editPracownicy/**").access("hasRole('ADMIN')")
                .antMatchers("/newPracownicy").access("hasRole('ADMIN')")

                .antMatchers("/umowy").access("hasRole('ADMIN')")
                .antMatchers("/editUmowy/").access("hasRole('ADMIN')")
                .antMatchers("/editUmowy/**").access("hasRole('ADMIN')")
                .antMatchers("/newUmowy").access("hasRole('ADMIN')")


                .antMatchers("/main_user").access("hasRole('USER')")
                .antMatchers("/editKlientUser/").access("hasRole('USER')")
                .antMatchers("/editKlientUser/**").access("hasRole('USER')")
                .antMatchers("/licznikiUser").access("hasRole('USER')")
                .antMatchers("/umowyUser").access("hasRole('USER')")
                .and()
                .formLogin()
                .loginPage("/login")
                .defaultSuccessUrl("/main")
                .permitAll()
                .and()
                .logout()
                .logoutUrl("/index")
                .logoutSuccessUrl("/index")
                .permitAll();
    }
}