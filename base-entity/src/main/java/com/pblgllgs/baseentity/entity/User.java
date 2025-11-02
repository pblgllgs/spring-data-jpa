package com.pblgllgs.baseentity.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table
public class User extends BaseEntity {

    private String username;

    private String password;

    private String email;

    @ManyToMany
    @JoinTable(
            name = "user_authority",
            joinColumns = {
                    @JoinColumn(name = "user_id", referencedColumnName = "id")
            },
            inverseJoinColumns = {
                    @JoinColumn(name = "authority_id", referencedColumnName = "id")
            }
    )
    private List<Authority> roles;

    public User(long id,String username, String password, String email) {
        super();
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public User() {
    }

    public void addAuthorities(Authority authority){
        if (!roles.contains(authority)){
            roles.add(authority);
        }
    }

    public void removeAuthority(Authority authority){
        roles.remove(authority);
    }
}
