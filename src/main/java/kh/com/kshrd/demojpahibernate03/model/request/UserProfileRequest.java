package kh.com.kshrd.demojpahibernate03.model.request;

import kh.com.kshrd.demojpahibernate03.model.UserProfile;
import lombok.*;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class UserProfileRequest {
    private String bio;
    private String gender;
    private String address;

    public UserProfile toEntity(){
        return new UserProfile(null, this.bio, this.gender, this.address, null);
    }
}
