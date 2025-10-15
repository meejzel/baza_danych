package BDBT_project.BDBT;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserLoginService implements UserDetailsService {

    @Autowired
    private KlientDAO klientDAO;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
       Klient klient = klientDAO.findByEmail(email);

        if (klient == null) {
            throw new UsernameNotFoundException("Invalid email");
        }

        return User.builder()
                .username(klient.getEmail())
                .password(klient.getHaslo())
                .roles("USER")
                .build();
    }
}

