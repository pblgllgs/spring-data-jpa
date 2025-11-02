package com.pblgllgs.baseentity.entity;

import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table
public class Authority extends BaseEntity{

    private UUID uuid;

    @OneToOne(
            mappedBy = "authority",
            orphanRemoval = true,
            fetch = FetchType.EAGER,
            cascade = {CascadeType.PERSIST, CascadeType.REMOVE}
    )
    private Role role;

    @ManyToMany(
            mappedBy = "roles"
    )
    private List<User> users;

    public Authority(long id,UUID uuid) {
        super();
        this.uuid = uuid;
    }

    public Authority() {

    }
}
