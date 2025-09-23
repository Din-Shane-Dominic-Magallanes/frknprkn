package com.app.frknprkn.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter

@Entity
@Table(name = "user_account")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String email;

    @JsonIgnore
    private String password;
    private String role;

    private String extrainfo;

    public User(Integer id, String email, String password, String role, String extrainfo) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.role = role;
        this.extrainfo = extrainfo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id)
                && Objects.equals(email, user.email)
                && Objects.equals(password, user.password)
                && Objects.equals(role, user.role)
                && Objects.equals(extrainfo, user.extrainfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email, password, role, extrainfo);
    }
}
