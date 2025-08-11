package kh.com.kshrd.demojpahibernate03.model.request;

import kh.com.kshrd.demojpahibernate03.model.User;
import kh.com.kshrd.demojpahibernate03.model.UserProfile;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequest {

    private String username;

    private String email;

    private String password;

    private UserProfileRequest userProfileRequest;

    public User toEntity(){
        return new User(null, this.username, this.email, this.password, null);
    }
}
