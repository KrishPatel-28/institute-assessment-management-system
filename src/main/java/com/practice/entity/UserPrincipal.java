package com.practice.entity;

import java.util.Collection;
import java.util.Collections;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class UserPrincipal implements UserDetails {

    /**
     * 
     */
    private static final long serialVersionUID = 1181532476504967832L;

    private Users user;

    public UserPrincipal(Users user) {
	this.user = user;
    }

    public Long getId() {
	return user.getId();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
	return Collections.singleton(new SimpleGrantedAuthority("ROLE_" + user.getRole().toString()));
    }

    @Override
    public @Nullable String getPassword() {
	return user.getPassword();
    }

    @Override
    public String getUsername() {
	return user.getUserName();
    }

    @Override
    public boolean isAccountNonExpired() {
	// TODO Auto-generated method stub
	return true;
    }

    @Override
    public boolean isAccountNonLocked() {
	// TODO Auto-generated method stub
	return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
	// TODO Auto-generated method stub
	return true;
    }

    @Override
    public boolean isEnabled() {
	// TODO Auto-generated method stub
	return user.getIsActive();
    }

}
