package kh.com.kshrd.demojpahibernate03.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import kh.com.kshrd.demojpahibernate03.model.response.UserProfileResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "user_profiles")
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bio;

    private String address;

    private String gender;

    @OneToOne
    @JoinColumn(name = "user_id")
//    @JsonBackReference
    private User user;

    public UserProfileResponse toResponse(){
        return new UserProfileResponse(this.id, this.bio, this.gender, this.address);
    }
}
