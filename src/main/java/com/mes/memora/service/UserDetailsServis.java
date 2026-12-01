
package com.mes.memora.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mes.memora.model.User;
import com.mes.memora.repository.UserRepository;

@Service
public class UserDetailsServis implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServis(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            throw new UsernameNotFoundException("Kullanıcı bulunamadı");
        }

        return user;
    }
}
