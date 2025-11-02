package com.pblgllgs.baseentity.entity;

import com.pblgllgs.baseentity.enums.Value;
import jakarta.persistence.*;

@Entity
public class Role extends BaseEntity {

    private Value value;

    @OneToOne(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.EAGER
    )
    @JoinColumn(
            name = "authority_id",
            referencedColumnName = "id",
            foreignKey = @ForeignKey(name = "authority_id_FK")
    )
    private Authority authority;

    public Role(long id,Value value, Authority authority) {
        super();
        this.value = value;
        this.authority = authority;
    }

    public Role() {
    }
}
