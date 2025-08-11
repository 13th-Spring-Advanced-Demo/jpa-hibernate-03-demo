package kh.com.kshrd.demojpahibernate03.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import kh.com.kshrd.demojpahibernate03.model.response.UserResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String email;

    private String password;

    @OneToOne(mappedBy = "user", cascade = CascadeType.PERSIST)
//    @JsonManagedReference
    private UserProfile userProfile;

    public UserResponse toResponse(){
        return new UserResponse(this.id, this.username, this.email, this.password, this.userProfile.toResponse());
    }
}
